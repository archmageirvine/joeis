package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302085
 * @author Gregory Morse
 */
public class A302085 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302085() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 3, 4);
  }
}
