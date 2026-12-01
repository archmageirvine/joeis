package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317237 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317237 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317237() {
    super(7, false, 0, 1, 2, 4, 6, 7, 8);
  }
}
