package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283281
 * @author Gregory Morse
 */
public class A283281 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283281() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 0, 1, 2);
  }
}
