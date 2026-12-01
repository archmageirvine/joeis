package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299681 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299681 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299681() {
    super(7, true, 0, 1, 2, 4, 5, 6, 7);
  }
}
