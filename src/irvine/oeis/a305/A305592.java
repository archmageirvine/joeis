package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305592 Number of n X 7 0..1 arrays with every element unequal to 0, 1, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305592 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305592() {
    super(7, false, 0, 1, 2, 3, 5, 6);
  }
}
