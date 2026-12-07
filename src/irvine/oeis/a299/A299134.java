package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299134 Number of n X 7 0..1 arrays with every element equal to 0, 2, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299134 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299134() {
    super(7, true, 0, 2, 3, 4, 5, 7);
  }
}
