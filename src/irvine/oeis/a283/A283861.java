package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283861
 * @author Gregory Morse
 */
public class A283861 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283861() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, 0, 1, 2, 3);
  }
}
