package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297920 Number of nX5 0..1 arrays with every element equal to 1, 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297920 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297920() {
    super(5, true, 1, 2, 3, 4);
  }
}
