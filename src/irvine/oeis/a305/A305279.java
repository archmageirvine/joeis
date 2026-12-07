package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305279 Number of nX6 0..1 arrays with every element unequal to 0, 2, 3, 4 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305279 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305279() {
    super(6, false, 0, 2, 3, 4, 8);
  }
}
