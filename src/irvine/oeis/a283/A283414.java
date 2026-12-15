package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283414
 * @author Gregory Morse
 */
public class A283414 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283414() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 0, 1, 2, 3);
  }
}
