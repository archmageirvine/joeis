package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297956 Number of nX5 0..1 arrays with every element equal to 1, 2, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297956 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297956() {
    super(5, true, 1, 2, 4, 5);
  }
}
