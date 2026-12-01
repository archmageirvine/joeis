package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299141 Number of nX7 0..1 arrays with every element equal to 1, 2, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299141 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299141() {
    super(7, true, 1, 2, 3, 4, 5, 7);
  }
}
