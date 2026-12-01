package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299371 Number of nX6 0..1 arrays with every element equal to 1, 2, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299371 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299371() {
    super(6, true, 1, 2, 3, 4, 5, 8);
  }
}
