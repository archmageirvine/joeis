package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296394
 * @author Gregory Morse
 */
public class A296394 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296394() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 1, 3);
  }
}
