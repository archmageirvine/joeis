package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296325
 * @author Gregory Morse
 */
public class A296325 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296325() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 2);
  }
}
