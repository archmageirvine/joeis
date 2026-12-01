package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299342 Number of nX5 0..1 arrays with every element equal to 0, 1, 2, 3, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299342 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299342() {
    super(5, true, 0, 1, 2, 3, 5, 8);
  }
}
