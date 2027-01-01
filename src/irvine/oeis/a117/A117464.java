package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A117464 Triangular numbers for which the product of the digits is a square.
 * @author Gregory Morse
 */
public class A117464 extends FilterSequence {

  /** Construct the sequence. */
  public A117464() {
    super(0, new A000217(), n -> Functions.DIGIT_PRODUCT.z(n).isSquare());
  }
}
