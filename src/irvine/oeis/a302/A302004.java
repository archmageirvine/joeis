package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302004
 * @author Gregory Morse
 */
public class A302004 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302004() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
