package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299219 Number of nX6 0..1 arrays with every element equal to 0, 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299219 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299219() {
    super(6, true, 0, 2, 3, 4, 6, 7);
  }
}
