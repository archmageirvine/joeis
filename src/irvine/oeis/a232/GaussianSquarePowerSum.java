package irvine.oeis.a232;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Component of the sum of n-th powers over the square [1,n]+i[1,n].
 * @author Gregory Morse
 */
class GaussianSquarePowerSum extends Sequence1 {

  private final boolean mImaginary;
  private final List<Z> mSums = new ArrayList<>();
  private int mN = 0;

  GaussianSquarePowerSum(final boolean imaginary) {
    mImaginary = imaginary;
    mSums.add(Z.ZERO);
  }

  @Override
  public Z next() {
    ++mN;
    Z power = Z.ONE;
    for (int k = 0; k < mN; ++k) {
      mSums.set(k, mSums.get(k).add(power));
      power = power.multiply(mN);
    }
    Z newSum = power;
    for (int j = 1; j < mN; ++j) {
      newSum = newSum.add(Z.valueOf(j).pow(mN));
    }
    mSums.add(newSum);
    Z sum = Z.ZERO;
    for (int k = mImaginary ? 1 : 0; k <= mN; k += 2) {
      final Z t = Binomial.binomial(mN, k).multiply(mSums.get(k)).multiply(mSums.get(mN - k));
      sum = (k & 2) == 0 ? sum.add(t) : sum.subtract(t);
    }
    return sum;
  }
}
