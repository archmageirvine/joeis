package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297888 Number of nX7 0..1 arrays with every element equal to 0, 1, 2 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297888 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297888() {
    super(7, true, 0, 1, 2, 4);
  }
}
