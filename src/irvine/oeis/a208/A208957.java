package irvine.oeis.a208;

import irvine.oeis.ExactDistanceNeighborStrip;

/**
 * A208957 Number of nX1 0..5 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A208957 extends ExactDistanceNeighborStrip {

  /** Construct the sequence. */
  public A208957() {
    super(0, 5);
  }
}
