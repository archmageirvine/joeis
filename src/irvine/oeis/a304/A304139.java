package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304139 Number of nX6 0..1 arrays with every element unequal to 0, 2, 3 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304139 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304139() {
    super(6, false, 0, 2, 3, 6);
  }
}
