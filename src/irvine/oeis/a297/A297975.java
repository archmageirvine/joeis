package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297975 Number of nX5 0..1 arrays with every element equal to 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297975 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297975() {
    super(5, true, 2, 3, 4, 5);
  }
}
