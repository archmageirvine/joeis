package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297874 Number of nX6 0..1 arrays with every element equal to 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297874 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297874() {
    super(6, true, 2, 3, 5);
  }
}
