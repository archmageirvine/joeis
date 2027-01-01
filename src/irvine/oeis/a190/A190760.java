package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A190760 Product of digits is divisible by number of digits.
 * @author Gregory Morse
 */
public class A190760 extends FilterSequence {

  /** Construct the sequence. */
  public A190760() {
    super(1, new A001477(), n -> Functions.DIGIT_PRODUCT.z(n).mod(Functions.DIGIT_LENGTH.i(n)) == 0);
  }
}
