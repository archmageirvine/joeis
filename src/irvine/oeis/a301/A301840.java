package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301840
 * @author Gregory Morse
 */
public class A301840 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301840() {
    super(7, Directions.HORIZONTAL_ANTIDIAGONAL, true, 0, 1, 2);
  }
}
