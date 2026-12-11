package irvine.oeis.a356;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A356093 a(n) = numerator((prime(n)-1)/prime(n)#), where prime(n)# = A002110(n) is the n-th primorial.
 * @author Gregory Morse
 */
public class A356093 extends Sequence1 {
  private final Fast mPrimes = new Fast();
  private final boolean mDenominator;
  private Z mP = Z.ONE;
  private Z mPrimorial = Z.ONE;

  /** Construct the sequence. */
  public A356093() {
    this(false);
  }

  /**
   * Choose the numerator or denominator of the least-missing-prime density.
   * @param denominator whether to return the denominator
   */
  protected A356093(final boolean denominator) {
    mDenominator = denominator;
  }

  @Override
  public Z next() {
    mP = mPrimes.nextPrime(mP);
    final Z predecessor = mP.subtract(1);
    // Every prime dividing p-1 occurs in p#, exactly once.
    final Z common = Functions.RAD.z(predecessor);
    if (mDenominator) {
      mPrimorial = mPrimorial.multiply(mP);
      return mPrimorial.divide(common);
    }
    return predecessor.divide(common);
  }
}
