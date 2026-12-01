package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317463 Number of nX6 0..1 arrays with every element unequal to 2, 3, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317463 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317463() {
    super(6, false, 2, 3, 4, 5, 6, 7, 8);
  }
}
