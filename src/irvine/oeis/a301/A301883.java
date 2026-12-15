package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301883
 * @author Gregory Morse
 */
public class A301883 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301883() {
    super(7, Directions.HORIZONTAL_ANTIDIAGONAL, true, 0, 1, 3);
  }
}
