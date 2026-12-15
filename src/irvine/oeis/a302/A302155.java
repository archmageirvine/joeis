package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302155
 * @author Gregory Morse
 */
public class A302155 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302155() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 2, 3, 4);
  }
}
