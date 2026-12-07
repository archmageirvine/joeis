package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305514 Number of nX6 0..1 arrays with every element unequal to 1, 2, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305514 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305514() {
    super(6, false, 1, 2, 5, 6, 8);
  }
}
