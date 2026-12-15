package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296586
 * @author Gregory Morse
 */
public class A296586 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296586() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 0, 2, 3);
  }
}
