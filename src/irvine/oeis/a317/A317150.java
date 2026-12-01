package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317150 Number of nX5 0..1 arrays with every element unequal to 0, 1, 2, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317150 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317150() {
    super(5, false, 0, 1, 2, 4, 5, 7, 8);
  }
}
