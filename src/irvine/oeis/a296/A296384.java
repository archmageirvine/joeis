package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296384
 * @author Gregory Morse
 */
public class A296384 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296384() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 1, 2);
  }
}
