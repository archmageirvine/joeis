package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301888
 * @author Gregory Morse
 */
public class A301888 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301888() {
    super(5, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 3);
  }
}
