package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305096 Number of nX7 0..1 arrays with every element unequal to 1, 2, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305096 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305096() {
    super(7, false, 1, 2, 4, 6, 7);
  }
}
