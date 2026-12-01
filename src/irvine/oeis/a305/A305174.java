package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305174 Number of nX7 0..1 arrays with every element unequal to 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305174 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305174() {
    super(7, false, 2, 3, 4, 6, 7);
  }
}
