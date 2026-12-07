package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305486 Number of nX5 0..1 arrays with every element unequal to 1, 2, 3, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305486 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305486() {
    super(5, false, 1, 2, 3, 6, 8);
  }
}
