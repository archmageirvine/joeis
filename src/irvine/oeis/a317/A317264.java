package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317264 Number of nX6 0..1 arrays with every element unequal to 0, 1, 3, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317264 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317264() {
    super(6, false, 0, 1, 3, 4, 6, 7, 8);
  }
}
