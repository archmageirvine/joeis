package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305285 Number of n X 5 0..1 arrays with every element unequal to 1, 2, 3, 4 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305285 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305285() {
    super(5, false, 1, 2, 3, 4, 8);
  }
}
