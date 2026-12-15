package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296393
 * @author Gregory Morse
 */
public class A296393 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296393() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 1, 3);
  }
}
