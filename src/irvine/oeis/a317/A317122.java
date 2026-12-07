package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317122 Number of nX5 0..1 arrays with every element unequal to 0, 1, 2, 3, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317122 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317122() {
    super(5, false, 0, 1, 2, 3, 5, 7, 8);
  }
}
