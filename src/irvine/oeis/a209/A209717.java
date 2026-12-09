package irvine.oeis.a209;

import irvine.oeis.ExactDistanceNeighborStrip;

/**
 * A209717 Number of nX1 0..4 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209717 extends ExactDistanceNeighborStrip {

  /** Construct the sequence. */
  public A209717() {
    super(0, 4);
  }
}
