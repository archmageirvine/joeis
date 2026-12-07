package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317432 Number of nX4 0..1 arrays with every element unequal to 1, 2, 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317432 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317432() {
    super(4, false, 1, 2, 3, 5, 6, 7, 8);
  }
}
