package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296639
 * @author Gregory Morse
 */
public class A296639 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296639() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, 1, 2, 4);
  }
}
