package irvine.oeis.a210;

import irvine.oeis.base.PandigitalProducts;

/**
 * A210013 Pandigital numbers (A050278) with each product of three adjacent digits visible as a substring of the digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A210013 extends PandigitalProducts {

  /** Construct the sequence. */
  public A210013() {
    super(10, 3);
  }
}
