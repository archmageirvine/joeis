package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;

/**
 * A339999 Squares that are divisible by both the sum of their digits and the product of their nonzero digits.
 * @author Gregory Morse
 */
public class A339999 extends FilterSequence {

  /** Construct the sequence. */
  public A339999() {
    super(1, new A000290(), n -> !n.isZero() && n.mod(Functions.DIGIT_SUM.z(n)).isZero() && n.mod(Functions.DIGIT_NZ_PRODUCT.z(n)).isZero());
  }
}
