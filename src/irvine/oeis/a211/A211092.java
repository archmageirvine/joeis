package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211092 1/4 the number of n X n 0..3 symmetric matrices with every element equal to two, three or four horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211092 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211092() {
    super(4, 0b11100, false);
  }
}
