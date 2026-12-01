package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299526 Number of nX6 0..1 arrays with every element equal to 1, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299526 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299526() {
    super(6, true, 1, 3, 4, 5, 6, 8);
  }
}
