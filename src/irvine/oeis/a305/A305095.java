package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305095 Number of nX6 0..1 arrays with every element unequal to 1, 2, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305095 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305095() {
    super(6, false, 1, 2, 4, 6, 7);
  }
}
