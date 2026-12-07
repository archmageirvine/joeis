package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297905 Number of nX6 0..1 arrays with every element equal to 0, 1, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297905 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297905() {
    super(6, true, 0, 1, 3, 4);
  }
}
