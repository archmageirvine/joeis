package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296632
 * @author Gregory Morse
 */
public class A296632 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296632() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 0, 2, 4);
  }
}
