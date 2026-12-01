package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297864 Number of nX6 0..1 arrays with every element equal to 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297864 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297864() {
    super(6, true, 2, 3, 4);
  }
}
