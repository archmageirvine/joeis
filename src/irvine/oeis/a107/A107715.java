package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A107715 Primes having only {0,1,2,3} as digits.
 * @author Gregory Morse
 */
public class A107715 extends Sequence1 {

  private final String mDigits;
  private long mN = 0;

  protected A107715(final String digits) {
    mDigits = digits;
  }

  /** Construct the sequence. */
  public A107715() {
    this("0123");
  }

  @Override
  public Z next() {
    while (true) {
      long n = ++mN;
      Z v = Z.ZERO;
      Z place = Z.ONE;
      while (n > 0) {
        if (mDigits.charAt(0) != '0') {
          --n;
        }
        v = v.add(place.multiply(mDigits.charAt((int) (n % mDigits.length())) - '0'));
        n /= mDigits.length();
        place = place.multiply(10);
      }
      if (v.isProbablePrime()) {
        return v;
      }
    }
  }
}
