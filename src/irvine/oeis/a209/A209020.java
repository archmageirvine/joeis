package irvine.oeis.a209;

import irvine.oeis.ExactDistanceNeighborStrip;

/**
 * A209020 Number of nX1 1..5 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209020 extends ExactDistanceNeighborStrip {

  /** Construct the sequence. */
  public A209020() {
    super(1, 5);
  }
}
