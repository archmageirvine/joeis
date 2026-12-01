package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317462 Number of nX5 0..1 arrays with every element unequal to 2, 3, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317462 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317462() {
    super(5, false, 2, 3, 4, 5, 6, 7, 8);
  }
}
