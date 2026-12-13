package irvine.oeis;

import irvine.math.z.Z;
import irvine.math.zi.GaussianFactorization;
import irvine.math.zi.Zi;

/**
 * Coordinate of a primitive representation of a split prime power as two squares.
 * @author Gregory Morse
 */
public class GaussianPrimePower extends Sequence1 {

  private final Zi mPrime;
  private final boolean mLarger;
  private Zi mPower = Zi.ONE;

  /**
   * Construct the sequence.
   * @param prime rational prime congruent to 1 modulo 4
   * @param larger select the larger coordinate instead of the smaller one
   */
  public GaussianPrimePower(final long prime, final boolean larger) {
    mPrime = GaussianFactorization.splitPrime(Z.valueOf(prime));
    mLarger = larger;
  }

  @Override
  public Z next() {
    mPower = mPower.multiply(mPrime);
    final Z a = mPower.re().abs();
    final Z b = mPower.im().abs();
    return mLarger ? a.max(b) : a.min(b);
  }
}
