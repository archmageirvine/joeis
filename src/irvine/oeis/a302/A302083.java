package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302083
 * @author Gregory Morse
 */
public class A302083 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302083() {
    super(4, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 3, 4);
  }
}
