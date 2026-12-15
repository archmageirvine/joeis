package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296334
 * @author Gregory Morse
 */
public class A296334 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296334() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 0, 2);
  }
}
