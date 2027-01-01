package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.a305.A305498;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A303500 The smallest positive even integer that can be written with n digits in base 3/2.
 * @author Gregory Morse
 */
public class A303500 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A303500() {
    super(0, new A305498(), A303500::expand);
  }

  /**
   * Write an integer in fractional base 3/2.
   * @param n nonnegative integer
   * @return digits in base 3/2
   */
  public static Z expand(final Z n) {
    return n.isZero() ? Z.ZERO : expand(n.divide(3).multiply2()).multiply(10).add(n.mod(3));
  }
}
