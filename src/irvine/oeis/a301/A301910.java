package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301910
 * @author Gregory Morse
 */
public class A301910 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301910() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 2, 3);
  }
}
