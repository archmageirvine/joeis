package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.a000.A000796;

/**
 * A135697 Palindromes formed from the reflected decimal expansion of Pi.
 * @author Gregory Morse
 */
public class A135697 extends A000796 {

  private final StringBuilder mDigits = new StringBuilder();
  private int mN = 0;

  @Override
  public Z next() {
    if ((++mN & 1) != 0) {
      mDigits.append(super.next());
    }
    return new Z(mDigits.substring(0, mN / 2) + new StringBuilder(mDigits).reverse());
  }
}
