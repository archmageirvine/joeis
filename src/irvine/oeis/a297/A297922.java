package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297922 Number of nX7 0..1 arrays with every element equal to 1, 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297922 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297922() {
    super(7, true, 1, 2, 3, 4);
  }
}
