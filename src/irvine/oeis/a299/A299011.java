package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299011 Number of nX4 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299011 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299011() {
    super(4, true, 0, 1, 2, 4, 5, 6);
  }
}
