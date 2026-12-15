package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301998
 * @author Gregory Morse
 */
public class A301998 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301998() {
    super(7, Directions.HORIZONTAL_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
