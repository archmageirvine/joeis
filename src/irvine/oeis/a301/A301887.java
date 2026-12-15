package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301887
 * @author Gregory Morse
 */
public class A301887 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301887() {
    super(4, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 3);
  }
}
