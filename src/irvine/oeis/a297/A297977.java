package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297977 Number of nX7 0..1 arrays with every element equal to 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297977 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297977() {
    super(7, true, 2, 3, 4, 5);
  }
}
