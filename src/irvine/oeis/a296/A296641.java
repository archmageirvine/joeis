package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296641
 * @author Gregory Morse
 */
public class A296641 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296641() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 1, 2, 4);
  }
}
