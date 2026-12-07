package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299086 Number of nX5 0..1 arrays with every element equal to 0, 1, 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299086 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299086() {
    super(5, true, 0, 1, 2, 3, 5, 7);
  }
}
