package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211086 1/4 the number of n X n 0..3 symmetric matrices with every element equal to zero, one, two or three horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211086 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211086() {
    super(4, 0b01111, false);
  }
}
