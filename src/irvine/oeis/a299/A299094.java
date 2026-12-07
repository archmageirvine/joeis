package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299094 Number of nX5 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299094 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299094() {
    super(5, true, 0, 1, 2, 4, 5, 7);
  }
}
