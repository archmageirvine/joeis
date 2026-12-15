package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301827
 * @author Gregory Morse
 */
public class A301827 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301827() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2);
  }
}
