package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302086
 * @author Gregory Morse
 */
public class A302086 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302086() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 3, 4);
  }
}
