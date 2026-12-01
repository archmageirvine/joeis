package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305346 Number of nX7 0..1 arrays with every element unequal to 0, 1, 3, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305346 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305346() {
    super(7, false, 0, 1, 3, 5, 8);
  }
}
