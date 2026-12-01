package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305364 Number of nX5 0..1 arrays with every element unequal to 1, 2, 3, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305364 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305364() {
    super(5, false, 1, 2, 3, 5, 8);
  }
}
