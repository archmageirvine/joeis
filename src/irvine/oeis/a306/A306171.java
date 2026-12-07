package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray;

/**
 * A306171 Number of nX7 0..1 arrays with every element unequal to 0, 1, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A306171 extends KingNeighborArray {

  /** Construct the sequence. */
  public A306171() {
    super(7, false, 0, 1, 3, 5, 6, 7);
  }
}
