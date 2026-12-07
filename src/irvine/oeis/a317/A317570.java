package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317570 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 3, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317570 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317570() {
    super(6, false, 0, 1, 2, 3, 4, 6, 7, 8);
  }
}
