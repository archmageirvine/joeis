package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296326 Number of nX7 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 2 neighboring 1s.
 * @author Gregory Morse
 */
public class A296326 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296326() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 2);
  }
}
