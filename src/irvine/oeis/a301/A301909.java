package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301909
 * @author Gregory Morse
 */
public class A301909 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301909() {
    super(5, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 2, 3);
  }
}
