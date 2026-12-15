package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295713
 * @author Gregory Morse
 */
public class A295713 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295713() {
    super(5, Directions.VERTICAL, 0, 1, 2, 4);
  }
}
