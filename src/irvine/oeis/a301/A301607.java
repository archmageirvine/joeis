package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301607 Number of nX7 0..1 arrays with every element equal to 0, 2 or 3 horizontally or vertically adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301607 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301607() {
    super(7, Directions.VERTICAL, true, 0, 2, 3);
  }
}
