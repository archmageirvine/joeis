package irvine.oeis.a273;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a005.A005153;

/**
 * A273773 Primes p such that no practical number (A005153) exists between p and its successor.
 * @author Gregory Morse
 */
public class A273773 extends Sequence1 {

  private final Sequence mPrimes = new A000040();
  private final Sequence mPractical = new A005153();
  private Z mP = mPrimes.next();
  private Z mQ = mPractical.next();

  @Override
  public Z next() {
    while (true) {
      final Z p = mP;
      mP = mPrimes.next();
      while (mQ.compareTo(p) < 0) {
        mQ = mPractical.next();
      }
      if (mQ.compareTo(mP) >= 0) {
        return p;
      }
    }
  }
}
