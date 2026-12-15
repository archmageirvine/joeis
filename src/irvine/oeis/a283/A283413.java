package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283413
 * @author Gregory Morse
 */
public class A283413 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283413() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 0, 1, 2, 3);
  }
}
