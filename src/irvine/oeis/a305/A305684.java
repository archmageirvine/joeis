package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305684 Number of nX7 0..1 arrays with every element unequal to 0, 2, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305684 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305684() {
    super(7, false, 0, 2, 3, 4, 5, 6);
  }
}
