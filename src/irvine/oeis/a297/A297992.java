package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297992 Number of nX7 0..1 arrays with every element equal to 1, 2, 3 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297992 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297992() {
    super(7, true, 1, 2, 3, 6);
  }
}
