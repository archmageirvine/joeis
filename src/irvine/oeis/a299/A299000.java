package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299000 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299000 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299000() {
    super(7, true, 0, 1, 2, 3, 4, 6);
  }
}
