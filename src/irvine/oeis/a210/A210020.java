package irvine.oeis.a210;

import irvine.oeis.base.PandigitalProducts;

/**
 * A210020 In base 9, numbers n which have 9 distinct digits, do not start with 0, and have property that the product (written in base 9) of any two adjacent digits is a substring of n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A210020 extends PandigitalProducts {

  /** Construct the sequence. */
  public A210020() {
    super(9, 2);
  }
}
