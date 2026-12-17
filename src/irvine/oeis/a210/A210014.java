package irvine.oeis.a210;

import irvine.oeis.base.PandigitalProducts;

/**
 * A210014 Pandigital numbers (A050278) with each product of four adjacent digits visible as a substring of the digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A210014 extends PandigitalProducts {

  /** Construct the sequence. */
  public A210014() {
    super(10, 4);
  }
}
