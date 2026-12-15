package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296553
 * @author Gregory Morse
 */
public class A296553 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296553() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 3, 6);
  }
}
