package irvine.oeis.a169;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.base.CarrylessDigitArithmetic;

/**
 * A169903 Primitive primes in carryless arithmetic mod 10.
 * @author Gregory Morse
 */
public class A169903 extends FilterSequence {

  private static boolean primitive(final Z p) {
    for (int unit = 3; unit < 10; unit += 2) {
      if (unit != 5 && CarrylessDigitArithmetic.multiply(10, p, unit).compareTo(p) < 0) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A169903() {
    super(1, new A169887(), A169903::primitive);
  }
}
