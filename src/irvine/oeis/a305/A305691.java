package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305691 Number of nX7 0..1 arrays with every element unequal to 1, 2, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305691 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305691() {
    super(7, false, 1, 2, 3, 4, 5, 6);
  }
}
