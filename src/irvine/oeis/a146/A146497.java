package irvine.oeis.a146;

import irvine.oeis.WindowNeighborSequence;

/**
 * A146497 Number of n X n arrays of squares of integers with every (n-1)X(n-1) subblock summing to 13 and every element equal to at least one neighbor.
 * element equal to at least one neighbor.
 * @author Gregory Morse
 */
public class A146497 extends WindowNeighborSequence {

  /** Construct the sequence. */
  public A146497() {
    super(1, 13);
  }
}
