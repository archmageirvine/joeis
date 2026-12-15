package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301956
 * @author Gregory Morse
 */
public class A301956 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301956() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2, 3);
  }
}
