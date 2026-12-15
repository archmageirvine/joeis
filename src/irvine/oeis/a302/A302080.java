package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302080
 * @author Gregory Morse
 */
public class A302080 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302080() {
    super(7, Directions.HORIZONTAL_ANTIDIAGONAL, true, 0, 1, 3, 4);
  }
}
