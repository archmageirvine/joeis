package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317457 Number of nX7 0..1 arrays with every element unequal to 1, 2, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317457 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317457() {
    super(7, false, 1, 2, 4, 5, 6, 7, 8);
  }
}
