package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296640
 * @author Gregory Morse
 */
public class A296640 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296640() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 1, 2, 4);
  }
}
