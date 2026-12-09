package irvine.oeis.a209;

import irvine.oeis.ExactDistanceNeighborStrip;

/**
 * A209055 Number of n X 1 1..6 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209055 extends ExactDistanceNeighborStrip {

  /** Construct the sequence. */
  public A209055() {
    super(1, 6);
  }
}
