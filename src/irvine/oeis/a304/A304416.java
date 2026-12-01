package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304416 Number of nX5 0..1 arrays with every element unequal to 0, 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304416 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304416() {
    super(5, false, 0, 2, 3, 4, 5);
  }
}
