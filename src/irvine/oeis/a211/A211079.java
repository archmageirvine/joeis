package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211079 1/4 the number of n X n 0..3 symmetric matrices with every element equal to zero or two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211079 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211079() {
    super(4, 0b00101, false);
  }
}
