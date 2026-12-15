package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283548
 * @author Gregory Morse
 */
public class A283548 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283548() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, 0, 1);
  }
}
