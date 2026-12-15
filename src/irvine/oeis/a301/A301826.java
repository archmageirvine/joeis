package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301826
 * @author Gregory Morse
 */
public class A301826 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301826() {
    super(5, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2);
  }
}
