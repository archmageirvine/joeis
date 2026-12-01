package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304301 Number of nX7 0..1 arrays with every element unequal to 1, 2, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304301 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304301() {
    super(7, false, 1, 2, 5, 8);
  }
}
