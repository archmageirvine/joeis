package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316800 Number of nX7 0..1 arrays with every element unequal to 2, 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316800 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316800() {
    super(7, false, 2, 3, 5, 6, 7, 8);
  }
}
