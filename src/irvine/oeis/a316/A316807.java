package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316807 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316807 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316807() {
    super(7, false, 0, 1, 2, 3, 4, 5, 6);
  }
}
