package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299347 Number of nX5 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299347 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299347() {
    super(5, true, 0, 1, 2, 4, 5, 8);
  }
}
