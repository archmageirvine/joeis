package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296585
 * @author Gregory Morse
 */
public class A296585 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296585() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 0, 2, 3);
  }
}
