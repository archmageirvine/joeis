package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;

/**
 * A117680 Squares for which the sum of the digits, the product of the digits, the digital root and the multiplicative digital root are all squares.
 * @author Gregory Morse
 */
public class A117680 extends FilterSequence {

  /** Construct the sequence. */
  public A117680() {
    super(1, new A000290(), n -> !n.isZero() && Functions.DIGIT_SUM.z(n).isSquare() && Functions.DIGIT_PRODUCT.z(n).isSquare()
      && Functions.DIGIT_SUM_ROOT.z(n).isSquare() && Functions.DIGIT_PRODUCT_ROOT.z(n).isSquare());
  }
}
