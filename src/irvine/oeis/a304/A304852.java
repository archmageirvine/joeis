package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304852 Number of nX5 0..1 arrays with every element unequal to 0, 1, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304852 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304852() {
    super(5, false, 0, 1, 3, 4, 7);
  }
}
