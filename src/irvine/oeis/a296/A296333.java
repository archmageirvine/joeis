package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296333
 * @author Gregory Morse
 */
public class A296333 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296333() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 0, 2);
  }
}
