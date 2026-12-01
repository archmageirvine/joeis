package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305522 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305522 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305522() {
    super(7, false, 0, 1, 2, 3, 4, 5);
  }
}
