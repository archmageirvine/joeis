package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305222 Number of nX7 0..1 arrays with every element unequal to 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305222 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305222() {
    super(7, false, 2, 3, 5, 6, 7);
  }
}
