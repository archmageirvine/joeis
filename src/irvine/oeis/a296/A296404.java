package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296404
 * @author Gregory Morse
 */
public class A296404 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296404() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 2, 3);
  }
}
