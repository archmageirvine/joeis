package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283279
 * @author Gregory Morse
 */
public class A283279 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283279() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 0, 1, 2);
  }
}
