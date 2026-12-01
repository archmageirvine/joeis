package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317212 Number of nX5 0..1 arrays with every element unequal to 0, 2, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317212 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317212() {
    super(5, false, 0, 2, 3, 4, 5, 7, 8);
  }
}
