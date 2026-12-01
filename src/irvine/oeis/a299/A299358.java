package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299358 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 3, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299358 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299358() {
    super(7, true, 0, 1, 2, 3, 6, 8);
  }
}
