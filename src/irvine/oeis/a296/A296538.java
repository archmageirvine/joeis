package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296538
 * @author Gregory Morse
 */
public class A296538 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296538() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 2, 4);
  }
}
