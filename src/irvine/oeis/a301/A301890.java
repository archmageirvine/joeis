package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301890
 * @author Gregory Morse
 */
public class A301890 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301890() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 3);
  }
}
