package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305648 Number of nX7 0..1 arrays with every element unequal to 0, 1, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305648 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305648() {
    super(7, false, 0, 1, 3, 4, 5, 6);
  }
}
