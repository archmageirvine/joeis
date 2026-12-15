package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296596
 * @author Gregory Morse
 */
public class A296596 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296596() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 1, 2, 3);
  }
}
