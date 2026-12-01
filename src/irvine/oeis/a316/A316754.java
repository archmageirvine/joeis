package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316754 Number of nX5 0..1 arrays with every element unequal to 1, 2, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316754 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316754() {
    super(5, false, 1, 2, 4, 6, 7, 8);
  }
}
