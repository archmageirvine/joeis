package irvine.oeis.a239;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;
import irvine.oeis.LambdaSequence;

/**
 * A239039 Number of n X n 0..3 arrays with no element equal to one plus the sum of elements to its left or one plus the sum of the elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A239039 extends LambdaSequence {

  /** Construct the sequence. */
  public A239039() {
    super(1, n -> DirectionalPrefixAvoidanceSequence.count(Math.toIntExact(n), Math.toIntExact(n), 4, 1, 1, -1, -1));
  }
}
