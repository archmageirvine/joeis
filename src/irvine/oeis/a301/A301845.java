package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301845
 * @author Gregory Morse
 */
public class A301845 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301845() {
    super(5, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 2);
  }
}
