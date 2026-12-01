package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301612 Number of nX5 0..1 arrays with every element equal to 1, 2 or 3 horizontally or vertically adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301612 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301612() {
    super(5, Directions.VERTICAL, true, 1, 2, 3);
  }
}
