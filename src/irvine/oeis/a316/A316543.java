package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316543 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 4, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316543 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316543() {
    super(6, false, 0, 1, 2, 4, 7, 8);
  }
}
