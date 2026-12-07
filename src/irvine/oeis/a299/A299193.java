package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299193 Number of nX7 0..1 arrays with every element equal to 0, 1, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299193 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299193() {
    super(7, true, 0, 1, 3, 4, 6, 7);
  }
}
