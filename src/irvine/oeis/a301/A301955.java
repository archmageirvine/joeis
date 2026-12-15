package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301955
 * @author Gregory Morse
 */
public class A301955 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301955() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2, 3);
  }
}
