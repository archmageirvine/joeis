package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297914 Number of nX7 0..1 arrays with every element equal to 0, 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297914 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297914() {
    super(7, true, 0, 2, 3, 4);
  }
}
