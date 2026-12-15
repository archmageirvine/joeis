package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282860
 * @author Gregory Morse
 */
public class A282860 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282860() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 0, 1);
  }
}
