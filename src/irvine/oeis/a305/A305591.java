package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305591 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305591 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305591() {
    super(6, false, 0, 1, 2, 3, 5, 6);
  }
}
