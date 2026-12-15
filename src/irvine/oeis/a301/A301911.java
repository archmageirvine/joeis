package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301911
 * @author Gregory Morse
 */
public class A301911 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301911() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 2, 3);
  }
}
