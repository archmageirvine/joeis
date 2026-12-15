package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301847
 * @author Gregory Morse
 */
public class A301847 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301847() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 2);
  }
}
