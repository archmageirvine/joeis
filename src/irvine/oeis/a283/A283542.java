package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283542
 * @author Gregory Morse
 */
public class A283542 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283542() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, 0, 1);
  }
}
