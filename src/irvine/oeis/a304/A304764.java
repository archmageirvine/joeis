package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304764 Number of nX5 0..1 arrays with every element unequal to 2, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304764 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304764() {
    super(5, false, 2, 3, 4, 5, 6);
  }
}
