package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317156 Number of nX4 0..1 arrays with every element unequal to 0, 1, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317156 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317156() {
    super(4, false, 0, 1, 3, 4, 5, 7, 8);
  }
}
