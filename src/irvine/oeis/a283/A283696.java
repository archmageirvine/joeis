package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283696
 * @author Gregory Morse
 */
public class A283696 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283696() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, 0, 1, 2);
  }
}
