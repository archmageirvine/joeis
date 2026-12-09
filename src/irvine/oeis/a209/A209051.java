package irvine.oeis.a209;

import irvine.oeis.ExactDistanceNeighborStrip;

/**
 * A209051 Number of nX1 0..6 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209051 extends ExactDistanceNeighborStrip {

  /** Construct the sequence. */
  public A209051() {
    super(0, 6);
  }
}
