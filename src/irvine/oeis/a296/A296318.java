package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296318
 * @author Gregory Morse
 */
public class A296318 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296318() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 1);
  }
}
