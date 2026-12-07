package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299512 Number of nX6 0..1 arrays with every element equal to 1, 2, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299512 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299512() {
    super(6, true, 1, 2, 4, 5, 6, 8);
  }
}
