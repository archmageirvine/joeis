package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302001
 * @author Gregory Morse
 */
public class A302001 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302001() {
    super(4, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
