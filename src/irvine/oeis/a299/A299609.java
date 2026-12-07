package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299609 Number of nX5 0..1 arrays with every element equal to 1, 2, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299609 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299609() {
    super(5, true, 1, 2, 4, 6, 7, 8);
  }
}
