package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301668 Number of nX7 0..1 arrays with every element equal to 1, 2 or 4 horizontally or vertically adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301668 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301668() {
    super(7, Directions.VERTICAL, true, 1, 2, 4);
  }
}
