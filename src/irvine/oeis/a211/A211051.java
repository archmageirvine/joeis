package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211051 1/3 the number of n X n 0..2 symmetric matrices with every element equal to zero, two, three or four horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211051 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211051() {
    super(3, 0b11101, false);
  }
}
