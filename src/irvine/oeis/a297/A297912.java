package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297912 Number of n X 5 0..1 arrays with every element equal to 0, 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297912 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297912() {
    super(5, true, 0, 2, 3, 4);
  }
}
