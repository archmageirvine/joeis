package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296597
 * @author Gregory Morse
 */
public class A296597 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296597() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 1, 2, 3);
  }
}
