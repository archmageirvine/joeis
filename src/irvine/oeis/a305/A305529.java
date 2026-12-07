package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305529 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305529 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305529() {
    super(7, false, 0, 1, 2, 3, 4, 6);
  }
}
