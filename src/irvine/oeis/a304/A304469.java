package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304469 Number of nX5 0..1 arrays with every element unequal to 0, 1, 2, 3 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304469 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304469() {
    super(5, false, 0, 1, 2, 3, 6);
  }
}
