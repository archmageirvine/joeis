package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302084
 * @author Gregory Morse
 */
public class A302084 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302084() {
    super(5, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 3, 4);
  }
}
