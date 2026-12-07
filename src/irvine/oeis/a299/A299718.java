package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299718 Number of nX5 0..1 arrays with every element equal to 0, 2, 3, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299718 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299718() {
    super(5, true, 0, 2, 3, 4, 5, 6, 7);
  }
}
