package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296577
 * @author Gregory Morse
 */
public class A296577 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296577() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 0, 1, 3);
  }
}
