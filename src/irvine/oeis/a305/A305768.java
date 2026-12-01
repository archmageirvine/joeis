package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305768 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305768 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305768() {
    super(7, false, 0, 1, 2, 3, 4, 7);
  }
}
