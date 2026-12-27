package irvine.oeis.a189;

import irvine.oeis.ApollonianPacking;

/**
 * A189226 Curvatures in the nickel-dime-quarter Apollonian circle packing, ordered first by generation and then by size.
 * @author Gregory Morse
 */
public class A189226 extends ApollonianPacking {

  /** Construct the sequence. */
  public A189226() {
    super(1, Order.GENERATION, -11, 21, 24, 28);
  }
}
