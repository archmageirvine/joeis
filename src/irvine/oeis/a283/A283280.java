package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283280
 * @author Gregory Morse
 */
public class A283280 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283280() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 0, 1, 2);
  }
}
