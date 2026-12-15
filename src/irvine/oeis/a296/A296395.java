package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296395
 * @author Gregory Morse
 */
public class A296395 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296395() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 1, 3);
  }
}
