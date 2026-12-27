package irvine.oeis.a042;

import irvine.oeis.ApollonianPacking;

/**
 * A042944 Curvatures in diagram constructed by inscribing 2 circles of curvature 2 inside circle of curvature -1, continuing indefinitely to inscribe circles wherever possible.
 * @author Gregory Morse
 */
public class A042944 extends ApollonianPacking {

  /** Construct the sequence. */
  public A042944() {
    super(1, Order.DISTINCT, -1, 2, 2, 3);
  }
}
