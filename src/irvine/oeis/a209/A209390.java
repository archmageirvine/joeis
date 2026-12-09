package irvine.oeis.a209;

import irvine.oeis.ExactDistanceNeighborStrip;

/**
 * A209390 Number of nX1 1..4 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209390 extends ExactDistanceNeighborStrip {

  /** Construct the sequence. */
  public A209390() {
    super(1, 4);
  }
}
