package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296539
 * @author Gregory Morse
 */
public class A296539 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296539() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 2, 4);
  }
}
