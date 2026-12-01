package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297958 Number of nX7 0..1 arrays with every element equal to 1, 2, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297958 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297958() {
    super(7, true, 1, 2, 4, 5);
  }
}
