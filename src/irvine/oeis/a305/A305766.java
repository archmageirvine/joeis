package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305766 Number of nX5 0..1 arrays with every element unequal to 0, 1, 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305766 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305766() {
    super(5, false, 0, 1, 2, 3, 4, 7);
  }
}
