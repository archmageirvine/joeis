package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296326
 * @author Gregory Morse
 */
public class A296326 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296326() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 2);
  }
}
