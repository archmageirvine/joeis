package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304930 Number of nX7 0..1 arrays with every element unequal to 0, 1, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304930 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304930() {
    super(7, false, 0, 1, 3, 5, 7);
  }
}
