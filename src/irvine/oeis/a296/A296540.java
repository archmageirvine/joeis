package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296540
 * @author Gregory Morse
 */
public class A296540 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296540() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 2, 4);
  }
}
