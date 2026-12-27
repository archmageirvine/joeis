package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a084.A084945;

/**
 * A174975 Primes in the decimal digits of the Golomb-Dickman constant A084945.
 * @author Gregory Morse
 */
public class A174975 extends Sequence1 {

  private final A084945 mDigits = new A084945();
  private Z mPrefix = Z.ZERO;

  @Override
  public Z next() {
    do {
      mPrefix = mPrefix.multiply(10).add(mDigits.next());
    } while (!mPrefix.isProbablePrime());
    return mPrefix;
  }
}
