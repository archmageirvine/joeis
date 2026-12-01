package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305910 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305910 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305910() {
    super(7, false, 0, 1, 2, 4, 5, 7);
  }
}
