package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296319 Number of nX7 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 1 neighboring 1.
 * @author Gregory Morse
 */
public class A296319 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296319() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 1);
  }
}
