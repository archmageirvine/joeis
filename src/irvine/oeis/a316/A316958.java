package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316958 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316958 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316958() {
    super(6, false, 0, 1, 2, 3, 4, 5, 8);
  }
}
