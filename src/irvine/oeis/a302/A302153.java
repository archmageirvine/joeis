package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302153
 * @author Gregory Morse
 */
public class A302153 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302153() {
    super(5, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 2, 3, 4);
  }
}
