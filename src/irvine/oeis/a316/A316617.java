package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316617 Number of nX5 0..1 arrays with every element unequal to 0, 2, 3, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316617 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316617() {
    super(5, false, 0, 2, 3, 5, 7, 8);
  }
}
