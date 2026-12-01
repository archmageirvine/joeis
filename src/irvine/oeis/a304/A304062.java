package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304062 Number of nX5 0..1 arrays with every element unequal to 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304062 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304062() {
    super(5, false, 2, 3, 4, 5);
  }
}
