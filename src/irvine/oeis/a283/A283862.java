package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283862
 * @author Gregory Morse
 */
public class A283862 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283862() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, 0, 1, 2, 3);
  }
}
