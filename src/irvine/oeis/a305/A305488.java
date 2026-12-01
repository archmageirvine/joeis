package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305488 Number of n X 7 0..1 arrays with every element unequal to 1, 2, 3, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305488 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305488() {
    super(7, false, 1, 2, 3, 6, 8);
  }
}
