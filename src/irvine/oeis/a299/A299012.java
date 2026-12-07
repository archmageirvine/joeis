package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299012 Number of nX5 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299012 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299012() {
    super(5, true, 0, 1, 2, 4, 5, 6);
  }
}
