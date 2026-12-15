package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301908
 * @author Gregory Morse
 */
public class A301908 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301908() {
    super(4, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 2, 3);
  }
}
