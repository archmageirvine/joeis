package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283689
 * @author Gregory Morse
 */
public class A283689 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283689() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, 0, 1, 2);
  }
}
