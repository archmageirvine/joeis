package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296403
 * @author Gregory Morse
 */
public class A296403 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296403() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 2, 3);
  }
}
