package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305959 Number of n X 6 0..1 arrays with every element unequal to 1, 2, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305959 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305959() {
    super(6, false, 1, 2, 3, 4, 5, 7);
  }
}
