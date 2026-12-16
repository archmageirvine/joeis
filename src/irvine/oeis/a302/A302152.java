package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302152 Number of 4 X n 0..1 arrays with every element equal to 0, 2, 3 or 4 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302152 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302152() {
    super(4, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 2, 3, 4);
  }
}
