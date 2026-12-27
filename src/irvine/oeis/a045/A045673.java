package irvine.oeis.a045;

import irvine.oeis.ApollonianPacking;

/**
 * A045673 Curvatures in diagram constructed by inscribing 2 circles of curvature 0 and 1 inside circle of curvature 0, continuing indefinitely to inscribe circles wherever possible.
 * @author Gregory Morse
 */
public class A045673 extends ApollonianPacking {

  /** Construct the sequence. */
  public A045673() {
    super(0, Order.DISTINCT, 0, 0, 1, 1);
  }
}
