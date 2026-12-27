package irvine.oeis.a002;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A002132 Generalized sum of divisors function.
 * @author Sean A. Irvine
 */
public class A002132 extends AbstractSequence {

  /** Construct the sequence. */
  public A002132() {
    super(4);
  }

  private final ArrayList<Z> mSums = new ArrayList<>();
  private int mN = 3;

  // Sum of the coefficients of x^n in x^d/(1-x^d)^2 over odd d.
  private Z sum(final int n) {
    final int twos = Integer.numberOfTrailingZeros(n);
    return Functions.SIGMA1.z(n >> twos).shiftLeft(twos);
  }

  @Override
  public Z next() {
    ++mN;
    while (mSums.size() < mN) {
      mSums.add(sum(mSums.size() + 1));
    }
    // Subtract pairs of equal part sizes from the square of the sum.
    final int twos = Integer.numberOfTrailingZeros(mN);
    final Z equal = Functions.SIGMA.z(3, mN >> twos).shiftLeft(3 * twos).subtract(mSums.get(mN - 1)).divide(6);
    Z res = (mN & 1) == 0 ? mSums.get(mN / 2 - 1).square() : Z.ZERO;
    for (int k = 1; 2 * k < mN; ++k) {
      res = res.add(mSums.get(k - 1).multiply(mSums.get(mN - k - 1)).multiply2());
    }
    return res.subtract(equal).divide2();
  }
}
