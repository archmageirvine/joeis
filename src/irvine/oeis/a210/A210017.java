package irvine.oeis.a210;

import irvine.oeis.base.PandigitalProducts;

/**
 * A210017 In base 6, numbers n which have 6 distinct digits, do not start with 0, and have property that the product (written in base 6) of any two adjacent digits is a substring of n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A210017 extends PandigitalProducts {

  /** Construct the sequence. */
  public A210017() {
    super(6, 2);
  }
}
