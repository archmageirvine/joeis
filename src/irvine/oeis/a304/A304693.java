package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304693 Number of nX4 0..1 arrays with every element unequal to 1, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304693 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304693() {
    super(4, false, 1, 2, 3, 5, 6);
  }
}
