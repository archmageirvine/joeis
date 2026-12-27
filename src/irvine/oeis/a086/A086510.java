package irvine.oeis.a086;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.api.Matrix;
import irvine.math.function.Functions;
import irvine.math.graph.SemidefiniteAdjacency;
import irvine.math.group.MatrixRing;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A086510 Number of n X n real (0,1)-matrices with all eigenvalues &gt;= 0.
 * @author Sean A. Irvine
 */
public class A086510 extends Sequence0 {

  private final Map<List<Long>, Boolean> mCache = new HashMap<>();
  private int mN = -1;
  private Z mCount;
  private final Q[] mValues;
  private long[] mEntries;
  private long[][] mA;
  private long[][] mPower;
  private long[][] mNext;

  protected A086510(final Q e0, final Q e1) {
    mValues = new Q[] {e0, e1};
  }

  /** Construct the sequence. */
  public A086510() {
    this(Q.ZERO, Q.ONE);
  }

  // Hermite's criterion: the Hankel matrix of traces is positive semidefinite
  // iff all the roots are real. Once real, nonnegativity follows by testing
  // the shifted moments, since one can interpolate at all distinct roots.
  private boolean test(final Q[] traces) {
    final DefaultMatrix<Q> h = new DefaultMatrix<>(mN, mN, Q.ZERO);
    for (int shift = 0; shift <= 1; ++shift) {
      for (int i = 0; i < mN; ++i) {
        for (int j = i; j < mN; ++j) {
          h.set(i, j, traces[i + j + shift]);
        }
      }
      if (!SemidefiniteAdjacency.is(h)) {
        return false;
      }
    }
    return true;
  }

  private boolean is() {
    long trace = 0;
    for (int i = 0; i < mN; ++i) {
      trace += mA[i][i];
    }
    if (trace < 0) {
      return false;
    }
    final List<Long> traces = new ArrayList<>(2 * mN);
    traces.add((long) mN);
    traces.add(trace);
    long[][] power = mA;
    for (int k = 2; k < 2 * mN; ++k) {
      long sum = 0;
      final long[][] next = (k & 1) == 0 ? mPower : mNext;
      for (int i = 0; i < mN; ++i) {
        for (int j = 0; j < mN; ++j) {
          long t = 0;
          for (int l = 0; l < mN; ++l) {
            t += power[i][l] * mA[l][j];
          }
          next[i][j] = t;
        }
        sum += next[i][i];
      }
      if (sum < 0 || (k == 2 && (sum > trace * trace || mN * sum < trace * trace))) {
        return false;
      }
      traces.add(sum);
      power = next;
    }
    return mCache.computeIfAbsent(traces, t -> test(t.stream().map(Q::new).toArray(Q[]::new)));
  }

  // Sort rows by diagonal entry and number of 1-bits. These keys are permuted
  // by simultaneous row and column permutations, hence the multinomial weight.
  private void search(final int row, final int key, final int run, final long divisor) {
    if (row == mN) {
      if (is()) {
        mCount = mCount.add(Functions.FACTORIAL.z(mN).divide(divisor));
      }
      return;
    }
    for (int mask = 0; mask < 1 << mN; ++mask) {
      final int k = Integer.bitCount(mask) * 2 + ((mask >>> row) & 1);
      if (k >= key) {
        for (int j = 0; j < mN; ++j) {
          mA[row][j] = mEntries[(mask >>> j) & 1];
        }
        final int length = k == key ? run + 1 : 1;
        search(row + 1, k, length, divisor * length);
      }
    }
  }

  // For entries or dimensions beyond the long arithmetic bound.
  private Z search(final DefaultMatrix<Q> matrix, final int position) {
    if (position == mN * mN) {
      final MatrixRing<Q> ring = new MatrixRing<>(mN, Rationals.SINGLETON);
      Matrix<Q> power = ring.one();
      final Q[] traces = new Q[2 * mN];
      for (int k = 0; k < traces.length; ++k) {
        Q trace = Q.ZERO;
        for (int i = 0; i < mN; ++i) {
          trace = trace.add(power.get(i, i));
        }
        traces[k] = trace;
        power = ring.multiply(power, matrix);
      }
      return test(traces) ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (final Q value : mValues) {
      matrix.set(position / mN, position % mN, value);
      sum = sum.add(search(matrix, position + 1));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // A trace of degree k is bounded by (n*max|a_ij|)^k.
    final Z bound = mValues[0].num().abs().max(mValues[1].num().abs()).multiply(mN);
    if (mN > 20 || !mValues[0].den().equals(Z.ONE) || !mValues[1].den().equals(Z.ONE) || bound.pow(2 * mN).bitLength() > 63) {
      return search(new DefaultMatrix<>(mN, mN, Q.ZERO), 0);
    }
    mEntries = new long[] {mValues[0].num().longValueExact(), mValues[1].num().longValueExact()};
    mCache.clear();
    mCount = Z.ZERO;
    mA = new long[mN][mN];
    mPower = new long[mN][mN];
    mNext = new long[mN][mN];
    search(0, -1, 0, 1);
    return mCount;
  }
}
