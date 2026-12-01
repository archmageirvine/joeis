package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317219 Number of nX5 0..1 arrays with every element unequal to 1, 2, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317219 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317219() {
    super(5, false, 1, 2, 3, 4, 5, 7, 8);
  }
}
