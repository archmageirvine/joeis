package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305774 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305774 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305774() {
    super(6, false, 0, 1, 2, 3, 5, 7);
  }
}
