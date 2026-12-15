package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283863
 * @author Gregory Morse
 */
public class A283863 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283863() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, 0, 1, 2, 3);
  }
}
