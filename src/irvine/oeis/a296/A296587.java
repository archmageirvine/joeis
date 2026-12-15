package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296587
 * @author Gregory Morse
 */
public class A296587 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296587() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 0, 2, 3);
  }
}
