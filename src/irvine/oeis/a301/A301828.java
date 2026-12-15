package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301828
 * @author Gregory Morse
 */
public class A301828 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301828() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2);
  }
}
