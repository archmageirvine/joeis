package irvine.oeis.a239;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;

/**
 * A239990 Number of 6Xn 0..3 arrays with no element equal to zero plus the sum of elements to its left or two plus the sum of the elements above it or one plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A239990 extends DirectionalPrefixAvoidanceSequence {

  /** Construct the sequence. */
  public A239990() {
    super(6, 4, 0, 2, 1, -1, true);
  }
}
