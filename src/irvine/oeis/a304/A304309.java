package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304309 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304309 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304309() {
    super(7, false, 0, 1, 2, 3, 5);
  }
}
