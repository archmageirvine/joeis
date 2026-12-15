package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302002
 * @author Gregory Morse
 */
public class A302002 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302002() {
    super(5, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
