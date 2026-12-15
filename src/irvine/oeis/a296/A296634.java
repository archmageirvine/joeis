package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296634
 * @author Gregory Morse
 */
public class A296634 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296634() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 0, 2, 4);
  }
}
