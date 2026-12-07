package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299133 Number of nX6 0..1 arrays with every element equal to 0, 2, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299133 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299133() {
    super(6, true, 0, 2, 3, 4, 5, 7);
  }
}
