package irvine.oeis.a022;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a137.A137251;

/**
 * A022494 Number of connected regular linearized chord diagrams of degree n.
 * @author Sean A. Irvine
 */
public class A022494 extends A137251 {

  /** Construct the sequence. */
  public A022494() {
    super(0);
  }

  // After Gheorghe Coserea

  private final List<Z> mB = new ArrayList<>();
  private final List<Z[]> mRows = new ArrayList<>();
  private final List<List<Z>> mPowers = new ArrayList<>();
  private Z[][] mPrefix = {{Z.ONE}};

  // Accumulate the recurrence of A137251 forward. For t ascents,
  // keep prefix sums of counts indexed by the last entry.
  private void step(final int n) {
    final Z[] row = new Z[n];
    for (int t = 0; t < n; ++t) {
      row[t] = mPrefix[t][t];
    }
    mRows.add(row);
    final Z[][] next = new Z[n + 1][];
    for (int t = 0; t <= n; ++t) {
      next[t] = new Z[t + 1];
      Z sum = Z.ZERO;
      for (int j = 0; j <= t; ++j) {
        if (t < n) {
          sum = sum.add(row[t]).subtract(j == 0 ? Z.ZERO : mPrefix[t][j - 1]);
        }
        if (j > 0) {
          sum = sum.add(mPrefix[t - 1][j - 1]);
        }
        next[t][j] = sum;
      }
    }
    mPrefix = next;
  }

  @Override
  public Z next() {
    final int n = mB.size();
    if (n == 0) {
      mB.add(Z.ONE);
      mPowers.add(new ArrayList<>());
      mPowers.get(0).add(Z.ONE);
      return Z.ONE;
    }
    step(n);
    // Series reversion gives B = 1 + Sum_{k>=0} x^(k+1) P_k(1/B)/B,
    // where P_k is row k of A137251. Extend the powers B^(-h).
    mPowers.get(0).add(Z.ZERO);
    mPowers.add(new ArrayList<>());
    for (int h = 1; h <= n; ++h) {
      final int m = n - h;
      Z coeff = mPowers.get(h - 1).get(m);
      for (int j = 1; j <= m; ++j) {
        coeff = coeff.subtract(mB.get(j).multiply(mPowers.get(h).get(m - j)));
      }
      mPowers.get(h).add(coeff);
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      for (int t = 0; t <= k; ++t) {
        sum = sum.add(mRows.get(k)[t].multiply(mPowers.get(t + 1).get(n - 1 - k)));
      }
    }
    mB.add(sum);
    return sum;
  }
}
