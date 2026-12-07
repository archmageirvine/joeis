package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305013 Number of nX6 0..1 arrays with every element unequal to 1, 2, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305013 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305013() {
    super(6, false, 1, 2, 4, 5, 7);
  }
}
