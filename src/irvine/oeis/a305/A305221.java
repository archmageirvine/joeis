package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305221 Number of nX6 0..1 arrays with every element unequal to 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305221 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305221() {
    super(6, false, 2, 3, 5, 6, 7);
  }
}
