package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316119 Number of nX4 0..1 arrays with every element unequal to 0, 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316119 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316119() {
    super(4, false, 0, 2, 3, 5, 6, 7);
  }
}
