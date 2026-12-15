package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302152
 * @author Gregory Morse
 */
public class A302152 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302152() {
    super(4, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 2, 3, 4);
  }
}
