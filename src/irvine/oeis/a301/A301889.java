package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301889
 * @author Gregory Morse
 */
public class A301889 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301889() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 3);
  }
}
