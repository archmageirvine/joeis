package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305455 Number of nX6 0..1 arrays with every element unequal to 2, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305455 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305455() {
    super(6, false, 2, 3, 4, 5, 8);
  }
}
