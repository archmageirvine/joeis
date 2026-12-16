package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302084 Number of 5 X n 0..1 arrays with every element equal to 0, 1, 3 or 4 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302084 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302084() {
    super(5, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 3, 4);
  }
}
