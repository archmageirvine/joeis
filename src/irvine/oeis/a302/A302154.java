package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302154
 * @author Gregory Morse
 */
public class A302154 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302154() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 2, 3, 4);
  }
}
