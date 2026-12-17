package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211041 1/3 the number of n X n 0..2 symmetric matrices with every element equal to two or three horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211041 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211041() {
    super(3, 0b01100, false);
  }
}
