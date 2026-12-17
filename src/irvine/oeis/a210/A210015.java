package irvine.oeis.a210;

import irvine.oeis.base.PandigitalProducts;

/**
 * A210015 In base 4, numbers n which have 4 distinct digits, do not start with 0, and have property that the product (written in base 4) of any two adjacent digits is a substring of n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A210015 extends PandigitalProducts {

  /** Construct the sequence. */
  public A210015() {
    super(4, 2);
  }
}
