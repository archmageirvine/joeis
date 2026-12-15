package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301954
 * @author Gregory Morse
 */
public class A301954 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301954() {
    super(5, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2, 3);
  }
}
