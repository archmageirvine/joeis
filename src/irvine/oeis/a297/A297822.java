package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297822 Number of nX7 0..1 arrays with every element equal to 1, 2 or 3 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297822 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297822() {
    super(7, true, 1, 2, 3);
  }
}
