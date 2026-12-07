package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316799 Number of nX6 0..1 arrays with every element unequal to 2, 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316799 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316799() {
    super(6, false, 2, 3, 5, 6, 7, 8);
  }
}
