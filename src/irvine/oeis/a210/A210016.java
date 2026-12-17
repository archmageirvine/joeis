package irvine.oeis.a210;

import irvine.oeis.base.PandigitalProducts;

/**
 * A210016 In base 5, numbers n which have 5 distinct digits, do not start with 0, and have property that the product (written in base 5) of any two adjacent digits is a substring of n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A210016 extends PandigitalProducts {

  /** Construct the sequence. */
  public A210016() {
    super(5, 2);
  }
}
