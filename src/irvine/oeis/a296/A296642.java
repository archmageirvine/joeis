package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296642
 * @author Gregory Morse
 */
public class A296642 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296642() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 1, 2, 4);
  }
}
