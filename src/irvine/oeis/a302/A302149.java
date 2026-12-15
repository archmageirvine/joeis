package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302149
 * @author Gregory Morse
 */
public class A302149 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302149() {
    super(7, Directions.HORIZONTAL_ANTIDIAGONAL, true, 0, 2, 3, 4);
  }
}
