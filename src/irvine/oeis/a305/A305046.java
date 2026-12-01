package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305046 Number of nX7 0..1 arrays with every element unequal to 0, 2, 3, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305046 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305046() {
    super(7, false, 0, 2, 3, 6, 7);
  }
}
