package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301538 Number of n X 5 0..1 arrays with every element equal to 0, 1 or 3 horizontally or vertically adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301538 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301538() {
    super(5, Directions.VERTICAL, true, 0, 1, 3);
  }
}
