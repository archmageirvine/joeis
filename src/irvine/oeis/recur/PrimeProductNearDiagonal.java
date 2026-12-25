package irvine.oeis.recur;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients a fixed distance below the leading term of products of prime linear factors.
 * @author Gregory Morse
 */
public class PrimeProductNearDiagonal extends Sequence0 {

  private final Fast mPrime = new Fast();
  private final Z[] mCoefficients;
  private long mP = 1;

  /**
   * Construct the sequence for the product of the first n + distance factors.
   * @param distance distance from the leading coefficient
   */
  protected PrimeProductNearDiagonal(final int distance) {
    mCoefficients = new Z[distance + 1];
    Arrays.fill(mCoefficients, Z.ZERO);
    mCoefficients[0] = Z.ONE;
    for (int k = 1; k < distance; ++k) {
      advance();
    }
  }

  private void advance() {
    mP = mPrime.nextPrime(mP);
    for (int k = mCoefficients.length - 1; k > 0; --k) {
      mCoefficients[k] = mCoefficients[k].multiply(mP).subtract(mCoefficients[k - 1]);
    }
    mCoefficients[0] = mCoefficients[0].multiply(mP);
  }

  @Override
  public Z next() {
    advance();
    return mCoefficients[mCoefficients.length - 1];
  }
}
