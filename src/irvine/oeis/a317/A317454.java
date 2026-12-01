package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317454 Number of nX4 0..1 arrays with every element unequal to 1, 2, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317454 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317454() {
    super(4, false, 1, 2, 4, 5, 6, 7, 8);
  }
}
