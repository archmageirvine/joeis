package irvine.oeis.a327;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.partition.IntegerPartition;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A327371 Triangle read by rows where T(n,k) is the number of unlabeled simple graphs with n vertices and exactly k endpoints (vertices of degree 1).
 * @author Sean A. Irvine
 */
public class A327371 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A327371(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A327371() {
    super(0);
  }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final PolynomialRing<Polynomial<Z>> OUTER = new PolynomialRing<>(RING);
  private final List<Polynomial<Polynomial<Z>>> mBlocks = new ArrayList<>();
  private final Polynomial<Polynomial<Z>> mRaw = OUTER.empty();
  private int mN = -1;
  private int mM = 0;
  private final Polynomial<Polynomial<Z>> mGf = OUTER.empty();

  private static int edges(final int[] partition) {
    int cnt = 0;
    for (int i = 1; i < partition.length; ++i) {
      for (int j = 0; j < i; ++j) {
        cnt += Functions.GCD.i(partition[i], partition[j]);
      }
    }
    for (final int j : partition) {
      cnt += j / 2;
    }
    return cnt;
  }

  // Sum the contribution of the k-vertex graphs for up to d additional
  // vertices. Only cycles of length at most d affect the leaf factors.
  private Polynomial<Polynomial<Z>> block(final int k, final int d) {
    final Map<int[], Z> weights = new TreeMap<>(Arrays::compare);
    final IntegerPartition part = new IntegerPartition(k);
    int[] p;
    while ((p = part.next()) != null) {
      int start = 0;
      while (start < p.length && p[start] > d) {
        ++start;
      }
      weights.merge(Arrays.copyOfRange(p, start, p.length), IntegerPartition.permCount(p).shiftLeft(edges(p)), Z::add);
    }
    final Z[][] sums = new Z[d + 1][];
    for (int i = 0; i <= d; ++i) {
      sums[i] = new Z[i + 1];
      Arrays.fill(sums[i], Z.ZERO);
    }
    for (final Map.Entry<int[], Z> e : weights.entrySet()) {
      // The factor is P(x)/P(xy), P(x) = product (1-x^v).
      final Z[] num = new Z[d + 1];
      Arrays.fill(num, Z.ZERO);
      num[0] = Z.ONE;
      final Z[] den = num.clone();
      for (final int v : e.getKey()) {
        for (int i = d; i >= v; --i) {
          num[i] = num[i].subtract(num[i - v]);
        }
        for (int i = v; i <= d; ++i) {
          den[i] = den[i].add(den[i - v]);
        }
      }
      for (int i = 0; i <= d; ++i) {
        if (!num[i].isZero()) {
          final Z w = num[i].multiply(e.getValue());
          for (int j = 0; i + j <= d; ++j) {
            sums[i + j][j] = sums[i + j][j].add(w.multiply(den[j]));
          }
        }
      }
    }
    final Polynomial<Polynomial<Z>> res = OUTER.empty();
    final Z factorial = Functions.FACTORIAL.z(k);
    for (final Z[] sum : sums) {
      final Polynomial<Z> row = RING.empty();
      for (final Z v : sum) {
        row.add(v.divide(factorial));
      }
      res.add(row);
    }
    return res;
  }

  protected Polynomial<Polynomial<Z>> g(final int n) {
    while (mRaw.size() <= n) {
      final int r = mRaw.size();
      mBlocks.add(OUTER.empty());
      Polynomial<Z> sum = RING.zero();
      for (int k = 0; k <= r; ++k) {
        final int d = r - k;
        if (d >= mBlocks.get(k).size()) {
          mBlocks.set(k, block(k, Math.max(4, d + d / 2)));
        }
        sum = RING.add(sum, mBlocks.get(k).get(d));
      }
      mRaw.add(sum);
      // Multiply by (1 - x^2*y)/(1 - x^2*y^2).
      mGf.add(r < 2 ? sum : RING.add(RING.subtract(sum, mRaw.get(r - 2).shift(1)), mGf.get(r - 2).shift(2)));
    }
    return mGf.truncate(n);
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      g(++mN);
      mM = 0;
    }
    return mGf.coeff(mN).coeff(mM);
  }
}
