package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305180 Number of n X 6 0..1 arrays with every element unequal to 1, 2, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305180 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305180() {
    super(6, false, 1, 2, 5, 6, 7);
  }
}
