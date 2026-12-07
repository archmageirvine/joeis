package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304541 Number of nX5 0..1 arrays with every element unequal to 0, 1, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304541 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304541() {
    super(5, false, 0, 1, 3, 4, 6);
  }
}
