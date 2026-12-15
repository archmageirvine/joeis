package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301846
 * @author Gregory Morse
 */
public class A301846 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301846() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 2);
  }
}
