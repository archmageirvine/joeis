package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302462 Number of 4Xn 0..1 arrays with every element equal to 0, 2, 3 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302462 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302462() {
    super(4, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 2, 3, 5);
  }
}
