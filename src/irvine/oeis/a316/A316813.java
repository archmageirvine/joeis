package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316813 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316813 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316813() {
    super(6, false, 0, 1, 2, 3, 4, 5, 7);
  }
}
