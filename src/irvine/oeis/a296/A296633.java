package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296633
 * @author Gregory Morse
 */
public class A296633 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296633() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 0, 2, 4);
  }
}
