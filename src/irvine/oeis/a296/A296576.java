package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296576
 * @author Gregory Morse
 */
public class A296576 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296576() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 0, 1, 3);
  }
}
