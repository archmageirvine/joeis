package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A227655 Number A(n,k) of lattice paths from {n}^k to {0}^k using steps that decrement one component by 1 such that for each point (p_1,p_2,...,p_k) we have abs(p_{i}-p_{i+1}) &lt;= 1; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A227655 extends UpperLeftTriangle {

  private final List<Z> mPairs = new ArrayList<>();
  private Z[] mPrefix = {Z.ZERO, Z.ZERO, Z.ONE};
  private final List<Z> mTotals = new ArrayList<>();
  private Map<String, Z> mCounts;
  private String mFlat;

  /** Construct the sequence. */
  public A227655() {
    super(0);
    hasRAM(true);
    mPairs.add(Z.ONE);
    mPairs.add(Z.ONE);
  }

  // At height two, neighboring intervals between the first and second
  // steps in each direction must overlap. Insert a new pair i < j.
  // Exclude the old last interval lying entirely before i or after j
  // (by reversal). Prefix counts are by the last interval's right end.
  private Z pairs(final int k) {
    while (mPairs.size() <= k) {
      final int size = 2 * mPairs.size();
      final Z[] next = new Z[size + 1];
      next[0] = Z.ZERO;
      next[1] = Z.ZERO;
      Z before = Z.ZERO;
      for (int j = 2; j <= size; ++j) {
        before = before.add(mPrefix[j - 2]);
        final Z allowed = mPrefix[size - 2].subtract(mPrefix[size - j]).multiply(j - 1).subtract(before);
        next[j] = next[j - 1].add(allowed);
      }
      mPrefix = next;
      mPairs.add(next[size]);
    }
    return mPairs.get(k);
  }

  // Record only consecutive differences shifted by one. A step raises
  // one coordinate and hence changes at most two differences.
  private void advance() {
    final Map<String, Z> next = new HashMap<>();
    for (final Map.Entry<String, Z> e : mCounts.entrySet()) {
      final char[] v = e.getKey().toCharArray();
      for (int i = 0; i <= v.length; ++i) {
        if ((i == 0 || v[i - 1] < '2') && (i == v.length || v[i] > '0')) {
          if (i > 0) {
            ++v[i - 1];
          }
          if (i < v.length) {
            --v[i];
          }
          next.merge(new String(v), e.getValue(), Z::add);
          if (i > 0) {
            --v[i - 1];
          }
          if (i < v.length) {
            ++v[i];
          }
        }
      }
    }
    mCounts = next;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (k <= 1 || n == 0) {
      return Z.ONE;
    }
    if (n == 1) {
      return Functions.FACTORIAL.z(k);
    }
    if (n == 2) {
      return pairs(k);
    }
    if (mFlat == null || mFlat.length() != k - 1) {
      final char[] flat = new char[k - 1];
      Arrays.fill(flat, '1');
      mFlat = new String(flat);
      mCounts = Map.of(mFlat, Z.ONE);
      mTotals.clear();
      mTotals.add(Z.ONE);
    }
    // Returning to equal heights after nk steps forces each to equal n.
    while (mTotals.size() <= n) {
      for (int i = 0; i < k; ++i) {
        advance();
      }
      mTotals.add(mCounts.get(mFlat));
    }
    return mTotals.get(n);
  }
}
