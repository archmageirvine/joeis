package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316126 Number of nX4 0..1 arrays with every element unequal to 1, 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316126 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316126() {
    super(4, false, 1, 2, 3, 5, 6, 7);
  }
}
