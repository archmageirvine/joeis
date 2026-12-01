package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305527 Number of nX5 0..1 arrays with every element unequal to 0, 1, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305527 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305527() {
    super(5, false, 0, 1, 2, 3, 4, 6);
  }
}
