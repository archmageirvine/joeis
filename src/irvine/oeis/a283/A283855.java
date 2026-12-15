package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283855
 * @author Gregory Morse
 */
public class A283855 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283855() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, 0, 1, 2, 3);
  }
}
