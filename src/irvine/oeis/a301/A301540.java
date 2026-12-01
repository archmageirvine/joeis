package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301540 Number of nX7 0..1 arrays with every element equal to 0, 1 or 3 horizontally or vertically adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301540 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301540() {
    super(7, Directions.VERTICAL, true, 0, 1, 3);
  }
}
