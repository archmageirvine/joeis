package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296598
 * @author Gregory Morse
 */
public class A296598 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296598() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 1, 2, 3);
  }
}
