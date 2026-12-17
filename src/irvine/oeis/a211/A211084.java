package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211084 1/4 the number of n X n 0..3 symmetric matrices with every element equal to zero, two or three horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211084 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211084() {
    super(4, 0b01101, false);
  }
}
