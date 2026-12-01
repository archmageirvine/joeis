package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297949 Number of nX6 0..1 arrays with every element equal to 1, 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297949 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297949() {
    super(6, true, 1, 2, 3, 5);
  }
}
