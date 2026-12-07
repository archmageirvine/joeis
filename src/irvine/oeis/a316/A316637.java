package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316637 Number of nX4 0..1 arrays with every element unequal to 1, 2, 3, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316637 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316637() {
    super(4, false, 1, 2, 3, 5, 7, 8);
  }
}
