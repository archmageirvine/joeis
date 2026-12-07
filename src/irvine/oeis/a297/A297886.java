package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297886 Number of nX5 0..1 arrays with every element equal to 0, 1, 2 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297886 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297886() {
    super(5, true, 0, 1, 2, 4);
  }
}
