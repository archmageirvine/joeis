package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * Coefficients of xB(x), where B(x)^p = U(x)B(x^d U(x)).
 * Here U(x) = 1 + sum(c*x^r*B(x)^s), with strictly positive r.
 * @author Gregory Morse
 */
public class CompositionalPowerSequence extends Sequence1 {

  private final int mPower;
  private final int mDegree;
  private final int[][] mTerms;
  private final Sequence mUnitSeries;
  private final List<ArrayList<Z>> mOuterPowers = new ArrayList<>();
  private final List<ArrayList<Z>> mInnerPowers = new ArrayList<>();

  /**
   * Construct the series with B(0)=1.
   * @param power exponent p on the left
   * @param degree inner valuation d, at least two
   * @param terms triples (coefficient c, delay r, exponent s)
   */
  protected CompositionalPowerSequence(final int power, final int degree, final int[]... terms) {
    this(power, degree, null, terms);
  }

  /**
   * Construct the series with a specified unit series independent of B.
   * @param power exponent p on the left
   * @param degree inner valuation d, at least two
   * @param unit coefficients of U(x), beginning with 1
   */
  protected CompositionalPowerSequence(final int power, final int degree, final Sequence unit) {
    this(power, degree, unit, new int[0][]);
  }

  private CompositionalPowerSequence(final int power, final int degree, final Sequence unit, final int[]... terms) {
    mPower = power;
    mDegree = degree;
    mTerms = terms;
    mUnitSeries = unit == null ? null : unit.skip();
    int maxPower = power;
    for (final int[] term : terms) {
      maxPower = Math.max(maxPower, term[2]);
    }
    for (int k = 0; k < maxPower; ++k) {
      mOuterPowers.add(new ArrayList<>());
    }
    mInnerPowers.add(new ArrayList<>(List.of(Z.ONE)));
  }

  private Z right(final int n) {
    final List<Z> unit = mInnerPowers.get(0);
    Z total = mUnitSeries == null ? Z.ZERO : mUnitSeries.next();
    for (final int[] t : mTerms) {
      if (n >= t[1]) {
        total = total.add(mOuterPowers.get(t[2] - 1).get(n - t[1]).multiply(t[0]));
      }
    }
    unit.add(total);
    for (int j = 1; j <= n / mDegree; ++j) {
      final int k = n - mDegree * j;
      if (k == 0) {
        mInnerPowers.add(new ArrayList<>(List.of(Z.ONE)));
      } else {
        final List<Z> previous = mInnerPowers.get(j - 1);
        Z value = previous.get(k);
        for (int i = 1; i <= k; ++i) {
          value = value.add(unit.get(i).multiply(previous.get(k - i)));
        }
        mInnerPowers.get(j).add(value);
      }
      total = total.add(mOuterPowers.get(0).get(j).multiply(mInnerPowers.get(j).get(k)));
    }
    return total;
  }

  @Override
  public Z next() {
    final List<Z> series = mOuterPowers.get(0);
    final int n = series.size();
    if (n == 0) {
      for (final List<Z> powers : mOuterPowers) {
        powers.add(Z.ONE);
      }
      return Z.ONE;
    }
    final Z[] lower = new Z[mOuterPowers.size()];
    lower[0] = Z.ZERO;
    final Z value = right(n);
    for (int k = 1; k < lower.length; ++k) {
      final List<Z> prev = mOuterPowers.get(k - 1);
      Z total = lower[k - 1];
      for (int i = 1; i < n; ++i) {
        total = total.add(series.get(i).multiply(prev.get(n - i)));
      }
      lower[k] = total;
    }
    // At degree n, the only missing contribution to B^p is p times B[n].
    final Z[] qr = value.subtract(lower[mPower - 1]).divideAndRemainder(mPower);
    if (!qr[1].isZero()) {
      throw new ArithmeticException("Nonintegral series coefficient");
    }
    for (int k = 0; k < lower.length; ++k) {
      mOuterPowers.get(k).add(lower[k].add(qr[0].multiply(k + 1)));
    }
    return qr[0];
  }
}
