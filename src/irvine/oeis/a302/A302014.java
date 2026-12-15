package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302014
 * @author Gregory Morse
 */
public class A302014 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302014() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 2, 3);
  }
}
