package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302003
 * @author Gregory Morse
 */
public class A302003 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302003() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
