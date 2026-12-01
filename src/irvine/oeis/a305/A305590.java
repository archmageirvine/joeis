package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305590 Number of n X 5 0..1 arrays with every element unequal to 0, 1, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305590 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305590() {
    super(5, false, 0, 1, 2, 3, 5, 6);
  }
}
