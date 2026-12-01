package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297875 Number of n X 7 0..1 arrays with every element equal to 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297875 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297875() {
    super(7, true, 2, 3, 5);
  }
}
