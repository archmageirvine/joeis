package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A117720 Numbers for which the sum of the digits is the square root of the product of their digits.
 * @author Gregory Morse
 */
public class A117720 extends FilterSequence {

  /** Construct the sequence. */
  public A117720() {
    super(0, new A001477(), n -> Functions.DIGIT_SUM.z(n).square().equals(Functions.DIGIT_PRODUCT.z(n)));
  }
}
