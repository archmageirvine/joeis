package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317610 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317610 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317610() {
    super(7, false, 0, 1, 2, 4, 5, 6, 7, 8);
  }
}
