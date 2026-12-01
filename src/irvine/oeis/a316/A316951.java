package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316951 Number of nX6 0..1 arrays with every element unequal to 1, 2, 3, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316951 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316951() {
    super(6, false, 1, 2, 3, 4, 5, 6, 7);
  }
}
