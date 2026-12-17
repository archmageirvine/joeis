package irvine.oeis.a210;

import irvine.oeis.base.PandigitalProducts;

/**
 * A210019 In base 8, numbers n which have 8 distinct digits, do not start with 0, and have property that the product (written in base 8) of any two adjacent digits is a substring of n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A210019 extends PandigitalProducts {

  /** Construct the sequence. */
  public A210019() {
    super(8, 2);
  }
}
