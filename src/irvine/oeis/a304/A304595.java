package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304595 Number of nX6 0..1 arrays with every element unequal to 1, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304595 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304595() {
    super(6, false, 1, 2, 3, 4, 6);
  }
}
