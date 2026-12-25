package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.a006.A006995;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A162749 Write the n-th (odd) binary palindrome in binary. If there are an even number of digits, then combine the middle two digits into one digit. If there are an odd number of digits, then double the middle digit. a(n) is the decimal result.
 * @author Gregory Morse
 */
public class A162749 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A162749() {
    super(1, new A006995().skip(), A162749::changeCenter);
  }

  private static Z changeCenter(final Z n) {
    final String s = n.toString(2);
    final int m = s.length() / 2;
    final boolean even = (s.length() & 1) == 0;
    return new Z(s.substring(0, even ? m : m + 1) + s.substring(even ? m + 1 : m), 2);
  }
}
