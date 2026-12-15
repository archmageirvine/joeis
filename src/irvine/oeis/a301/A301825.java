package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301825
 * @author Gregory Morse
 */
public class A301825 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301825() {
    super(4, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2);
  }
}
