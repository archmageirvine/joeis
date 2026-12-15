package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296402
 * @author Gregory Morse
 */
public class A296402 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296402() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 2, 3);
  }
}
