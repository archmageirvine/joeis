package irvine.oeis.a210;

import irvine.oeis.base.PandigitalProducts;

/**
 * A210018 In base 7, numbers n which have 7 distinct digits, do not start with 0, and have property that the product (written in base 7) of any two adjacent digits is a substring of n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A210018 extends PandigitalProducts {

  /** Construct the sequence. */
  public A210018() {
    super(7, 2);
  }
}
