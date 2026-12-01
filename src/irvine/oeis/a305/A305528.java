package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305528 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305528 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305528() {
    super(6, false, 0, 1, 2, 3, 4, 6);
  }
}
