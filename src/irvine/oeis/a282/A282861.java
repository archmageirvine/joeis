package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282861
 * @author Gregory Morse
 */
public class A282861 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282861() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 0, 1);
  }
}
