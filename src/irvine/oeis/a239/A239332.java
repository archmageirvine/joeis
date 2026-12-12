package irvine.oeis.a239;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;
import irvine.oeis.LambdaSequence;

/**
 * A239332 Number of n X n 0..3 arrays with no element equal to one plus the sum of elements to its left or three plus the sum of the elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A239332 extends LambdaSequence {

  /** Construct the sequence. */
  public A239332() {
    super(1, n -> DirectionalPrefixAvoidanceSequence.count(Math.toIntExact(n), Math.toIntExact(n), 4, 1, 3, -1, -1));
  }
}
