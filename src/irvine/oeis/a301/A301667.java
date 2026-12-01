package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301667 Number of nX6 0..1 arrays with every element equal to 1, 2 or 4 horizontally or vertically adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301667 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301667() {
    super(6, Directions.VERTICAL, true, 1, 2, 4);
  }
}
