package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317609 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317609 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317609() {
    super(6, false, 0, 1, 2, 4, 5, 6, 7, 8);
  }
}
