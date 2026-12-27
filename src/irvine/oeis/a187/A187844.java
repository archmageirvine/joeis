package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A187844 Product of negated digits of n.
 * @author Gregory Morse
 */
public class A187844 extends LambdaSequence {

  /** Construct the sequence. */
  public A187844() {
    super(0, n -> Functions.DIGIT_PRODUCT.z(n).multiply((Functions.DIGIT_LENGTH.i(n) & 1) == 0 ? 1 : -1));
  }
}
