package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302074
 * @author Gregory Morse
 */
public class A302074 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302074() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 2, 4);
  }
}
