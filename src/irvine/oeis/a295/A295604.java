package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295604 Number of nX6 0..1 arrays with each 1 horizontally or vertically adjacent to 0, 2, 3 or 4 1s.
 * @author Gregory Morse
 */
public class A295604 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295604() {
    super(6, Directions.VERTICAL, 0, 2, 3, 4);
  }
}
