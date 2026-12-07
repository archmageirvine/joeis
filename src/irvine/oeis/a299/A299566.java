package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299566 Number of nX7 0..1 arrays with every element equal to 1, 2, 3, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299566 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299566() {
    super(7, true, 1, 2, 3, 5, 7, 8);
  }
}
