package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302072
 * @author Gregory Morse
 */
public class A302072 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302072() {
    super(5, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 2, 4);
  }
}
