package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296575
 * @author Gregory Morse
 */
public class A296575 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296575() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 0, 1, 3);
  }
}
