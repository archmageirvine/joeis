package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302073
 * @author Gregory Morse
 */
public class A302073 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302073() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 2, 4);
  }
}
