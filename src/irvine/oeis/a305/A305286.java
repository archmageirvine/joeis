package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305286 Number of nX6 0..1 arrays with every element unequal to 1, 2, 3, 4 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305286 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305286() {
    super(6, false, 1, 2, 3, 4, 8);
  }
}
