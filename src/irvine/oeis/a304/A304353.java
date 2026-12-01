package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304353 Number of nX6 0..1 arrays with every element unequal to 0, 1, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304353 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304353() {
    super(6, false, 0, 1, 3, 4, 5);
  }
}
