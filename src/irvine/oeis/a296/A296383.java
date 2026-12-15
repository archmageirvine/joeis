package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296383
 * @author Gregory Morse
 */
public class A296383 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296383() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 1, 2);
  }
}
