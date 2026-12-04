package irvine.oeis.a342;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.a004.A004490;

/**
 * A342012 Primorial deflation of the n-th colossally abundant number: the unique integer k such that A108951(k) = A004490(n).
 * @author Gregory Morse
 */
public class A342012 extends A004490 {

  private final Fast mPrime = new Fast();
  private Z mPrevious = Z.ONE;
  private Z mDeflated = Z.ONE;

  @Override
  public Z next() {
    final Z current = super.next();
    final Z p = current.divide(mPrevious);
    mPrevious = current;
    // The generator increments one prime exponent. Deflation takes
    // adjacent exponent differences, so only two exponents change.
    mDeflated = mDeflated.multiply(p);
    if (!p.equals(Z.TWO)) {
      mDeflated = mDeflated.divide(mPrime.prevPrime(p));
    }
    return mDeflated;
  }
}
