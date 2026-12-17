package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211087 1/4 the number of n X n 0..3 symmetric matrices with every element equal to zero, one or four horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211087 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211087() {
    super(4, 0b10011, false);
  }
}
