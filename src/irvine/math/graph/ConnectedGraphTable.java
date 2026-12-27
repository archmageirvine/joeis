package irvine.math.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Connected unlabeled graphs by vertices and edges, optionally allowing loops and multiple edges.
 * @author Gregory Morse
 */
public class ConnectedGraphTable {

  private final boolean mLoops;
  private final boolean mMultiple;
  private final boolean mNoEndpoints;
  private final List<Z[][]> mMarked = new ArrayList<>();
  private Z[][] mWeighted;
  private final List<Z[]> mAll = new ArrayList<>();
  private final List<Z[]> mLog = new ArrayList<>();
  private final List<Z[]> mConnected = new ArrayList<>();
  private int mOrder;
  private int mEdges;
  private int mNext;
  private int mBatch;
  private IntegerPartition mParts;
  private Z[] mSum;
  private int[] mLength;
  private int[][] mCoeffs;

  /**
   * Construct the table.
   * @param loops whether to allow loops
   * @param multiple whether to allow multiple edges
   */
  public ConnectedGraphTable(final boolean loops, final boolean multiple) {
    this(loops, multiple, false);
  }

  /**
   * Construct the table.
   * @param loops whether to allow loops
   * @param multiple whether to allow multiple edges
   * @param noEndpoints exclude degree-one vertices (loopless graphs only)
   */
  public ConnectedGraphTable(final boolean loops, final boolean multiple, final boolean noEndpoints) {
    if (loops && noEndpoints) {
      throw new IllegalArgumentException();
    }
    mNoEndpoints = noEndpoints;
    mMarked.add(null);
    mLoops = loops;
    mMultiple = multiple;
    mAll.add(new Z[]{Z.ONE});
    mLog.add(new Z[0]);
    mConnected.add(new Z[0]);
  }

  // Spread the Burnside sums over the vertices of a row as it is read.
  /**
   * Prepare counts for the requested rectangle.
   * @param vertices maximum number of vertices
   * @param edges maximum number of edges
   */
  public void prepare(final int vertices, final int edges) {
    if (mNoEndpoints && vertices > edges) {
      throw new IllegalArgumentException();
    }
    if (vertices <= mOrder && edges <= mEdges) {
      return;
    }
    mOrder = Math.max(vertices, mOrder);
    mEdges = Math.max(edges, mEdges);
    while (mAll.size() <= mOrder) {
      mAll.add(new Z[0]);
      mMarked.add(null);
      mLog.add(new Z[0]);
      mConnected.add(new Z[0]);
    }
    mNext = 1;
    mParts = null;
    Z partitions = Z.ZERO;
    for (int v = 1; v <= mOrder; ++v) {
      if (mAll.get(v).length <= mEdges) {
        partitions = partitions.add(Functions.PARTITIONS.z(v));
      }
    }
    mBatch = partitions.divide(mOrder).min(Z.valueOf(Integer.MAX_VALUE - 1)).intValueExact() + 1;
  }

  private void start() {
    mParts = new IntegerPartition(mNext);
    final int limit = mEdges + mEdges / 6;
    mSum = new Z[limit + 1];
    Arrays.fill(mSum, Z.ZERO);
    if (mNoEndpoints) {
      mWeighted = new Z[Math.min(mNext, limit - mNext) + 1][];
      mWeighted[0] = mSum;
      for (int i = 1; i < mWeighted.length; ++i) {
        mWeighted[i] = new Z[limit - i + 1];
        Arrays.fill(mWeighted[i], Z.ZERO);
      }
    }
    mLength = new int[limit + 1];
    // Even allowing repeated edges, no coefficient exceeds the number of
    // multisets of limit edges chosen from all possible labeled edges.
    final int bits = Binomial.binomial((long) mNext * (mNext + 1) / 2 + limit, limit).bitLength();
    mCoeffs = new int[limit + 1][(bits + 31) / 32];
  }

  // In-place addition of coefficients, using unsigned 32-bit limbs to avoid
  // allocating arbitrary-precision integers for each edge orbit.
  private void add(final int to, final int from) {
    final int used = mLength[from];
    if (used != 0) {
      final int[] a = mCoeffs[to];
      final int[] b = mCoeffs[from];
      final int len = mLength[to];
      int i = 0;
      long carry = 0;
      while (i < used || carry != 0) {
        if (i < used) {
          carry += b[i] & 0xFFFFFFFFL;
        }
        if (i < len) {
          carry += a[i] & 0xFFFFFFFFL;
        }
        a[i++] = (int) carry;
        carry >>>= 32;
      }
      mLength[to] = Math.max(len, i);
    }
  }

  private void orbit(final int size, final int count) {
    for (int j = 0; j < count; ++j) {
      if (mMultiple) {
        for (int i = size; i < mSum.length; ++i) {
          add(i, i - size);
        }
      } else {
        for (int i = mSum.length - 1; i >= size; --i) {
          add(i, i - size);
        }
      }
    }
  }

  private void accumulate(final int[] p) {
    Arrays.fill(mLength, 0);
    mLength[0] = 1;
    mCoeffs[0][0] = 1;
    for (int i = 0; i < p.length; ++i) {
      final int d = p[i];
      orbit(d, (d - 1) / 2 + (mLoops ? 1 : 0));
      if ((d & 1) == 0) {
        orbit(d / 2, 1);
      }
      for (int j = 0; j < i; ++j) {
        final int g = Functions.GCD.i(d, p[j]);
        orbit(d / g * p[j], g);
      }
    }
    final Z weight = IntegerPartition.permCount(p);
    // Inclusion-exclusion over endpoint cycles: a selected cycle of
    // length d adds d vertices and d edges with a minus sign.
    final Z[] mark = new Z[mNoEndpoints ? mWeighted.length : 1];
    mark[0] = Z.ONE;
    Arrays.fill(mark, 1, mark.length, Z.ZERO);
    if (mNoEndpoints) {
      for (final int d : p) {
        for (int i = mark.length - 1; i >= d; --i) {
          mark[i] = mark[i].subtract(mark[i - d]);
        }
      }
    }
    for (int i = 0; i < mSum.length; ++i) {
      if (mLength[i] != 0) {
        Z c = Z.ZERO;
        for (int j = mLength[i] - 1; j >= 0; --j) {
          c = c.shiftLeft(32).add(mCoeffs[i][j] & 0xFFFFFFFFL);
        }
        final Z term = weight.multiply(c);
        mSum[i] = mSum[i].add(term);
        for (int d = 1; d < mark.length && d + i < mSum.length; ++d) {
          if (!mark[d].isZero()) {
            mWeighted[d][i] = mWeighted[d][i].add(term.multiply(mark[d]));
          }
        }
      }
    }
  }

  private void advance(final int required) {
    int budget = mBatch;
    while (mNext <= mOrder && (budget > 0 || mNext <= required)) {
      if (mAll.get(mNext).length > mEdges) {
        ++mNext;
        continue;
      }
      if (mParts == null) {
        start();
      }
      final int[] p = mParts.next();
      if (p == null) {
        final Z f = Functions.FACTORIAL.z(mNext);
        for (int i = 0; i < mSum.length; ++i) {
          mSum[i] = mSum[i].divide(f);
        }
        if (mNoEndpoints) {
          for (int d = 1; d < mWeighted.length; ++d) {
            for (int i = 0; i < mWeighted[d].length; ++i) {
              mWeighted[d][i] = mWeighted[d][i].divide(f);
            }
          }
          mMarked.set(mNext, mWeighted);
        }
        mAll.set(mNext++, mSum);
        mParts = null;
      } else {
        accumulate(p);
        --budget;
      }
    }
  }

  private Z all(final int v, final int e) {
    if (v == 0) {
      return e == 0 ? Z.ONE : Z.ZERO;
    }
    Z sum = mAll.get(v)[e];
    if (mNoEndpoints) {
      for (int i = 1; i <= Math.min(v / 2, e); ++i) {
        sum = sum.add(mMarked.get(v - i)[i][e - i]);
      }
    }
    return sum;
  }

  /**
   * Count graphs without isolated vertices.
   * @param vertices number of vertices
   * @param edges number of edges
   * @return count
   */
  public Z covering(final int vertices, final int edges) {
    if (vertices > (mNoEndpoints ? 1L : 2L) * edges) {
      return Z.ZERO;
    }
    if (vertices == 0) {
      return edges == 0 ? Z.ONE : Z.ZERO;
    }
    prepare(mNoEndpoints ? edges : 2 * edges, edges);
    advance(vertices);
    return all(vertices, edges).subtract(all(vertices - 1, edges));
  }

  /**
   * Count connected graphs in the prepared rectangle.
   * @param vertices number of vertices
   * @param edges number of edges
   * @return count
   */
  public Z count(final int vertices, final int edges) {
    advance(vertices);
    // If F counts all graphs then [x^v y^e] x F_x/F is the sum of
    // (v/d) C(v/d,e/d) over d dividing gcd(v,e).
    for (int v = 1; v <= vertices; ++v) {
      final int first = mLog.get(v).length;
      if (first <= mEdges) {
        final Z[] log = Arrays.copyOf(mLog.get(v), mEdges + 1);
        final Z[] connected = Arrays.copyOf(mConnected.get(v), mEdges + 1);
        for (int e = first; e <= mEdges; ++e) {
          Z t = all(v, e).multiply(v);
          for (int i = 1; i < v; ++i) {
            final Z[] d = mLog.get(i);
            for (int k = 0; k <= e; ++k) {
              t = t.subtract(d[k].multiply(all(v - i, e - k)));
            }
          }
          log[e] = t;
          for (int r = 2; r <= v; ++r) {
            if (v % r == 0 && e % r == 0) {
              t = t.subtract(mConnected.get(v / r)[e / r].multiply(v / r));
            }
          }
          connected[e] = t.divide(v);
        }
        mLog.set(v, log);
        mConnected.set(v, connected);
      }
    }
    return mConnected.get(vertices)[edges];
  }
}
