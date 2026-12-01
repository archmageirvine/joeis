package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305481 Number of nX7 0..1 arrays with every element unequal to 0, 1, 3, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305481 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305481() {
    super(7, false, 0, 1, 3, 6, 8);
  }
}
