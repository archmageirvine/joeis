package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403521 Number of connected labeled block graphs on 2n vertices in which every vertex has odd degree.
 * @author Gregory Morse
 */
public class A403521 extends Sequence1 {

  private final List<Z> mU = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mV = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mExpU = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mExpV = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mExpNegV = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mSinhU = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mExpSinhU = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mCoshV = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN;

  // If E=exp(F), E'=F'E gives the next coefficient in the EGF convention.
  private Z exponential(final List<Z> f, final List<Z> e, final Z[] binomial, final boolean negative) {
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      if (!f.get(k).isZero()) {
        sum = sum.add(binomial[k - 1].multiply(f.get(k)).multiply(e.get(mN - k)));
      }
    }
    return negative ? sum.negate() : sum;
  }

  private Z advance() {
    final int d = mN++;
    final Z[] binomial = new Z[mN];
    binomial[0] = Z.ONE;
    for (int k = 1; k <= d; ++k) {
      binomial[k] = binomial[k - 1].multiply(d + 1L - k).divide(k);
    }
    Z value = Z.ZERO;
    // A=exp(cosh(V)-1) is even and sinh(U) is odd.
    // Thus exp(sinh(U)) supplies cosh or sinh depending on the degree.
    for (int k = 0; k <= d; k += 2) {
      value = value.add(binomial[k].multiply(mA.get(k)).multiply(mExpSinhU.get(d - k)));
    }
    mU.add((d & 1) == 0 ? value.multiply(mN) : Z.ZERO);
    mV.add((d & 1) == 0 ? Z.ZERO : value.multiply(mN));
    mExpU.add(exponential(mU, mExpU, binomial, false));
    mSinhU.add((mN & 1) == 0 ? Z.ZERO : mExpU.get(mN));
    mExpSinhU.add(exponential(mSinhU, mExpSinhU, binomial, false));
    mExpV.add(exponential(mV, mExpV, binomial, false));
    mExpNegV.add(exponential(mV, mExpNegV, binomial, true));
    mCoshV.add(mExpV.get(mN).add(mExpNegV.get(mN)).divide2());
    mA.add(exponential(mCoshV, mA, binomial, false));
    return value;
  }

  @Override
  public Z next() {
    advance(); // the odd-degree coefficient
    return advance(); // the even-degree coefficient, with the published factorial
  }
}
