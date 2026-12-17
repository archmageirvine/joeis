package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211091 1/4 the number of n X n 0..3 symmetric matrices with every element equal to zero, one, three or four horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211091 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211091() {
    super(4, 0b11011, false);
  }
}
