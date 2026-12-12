package irvine.oeis.a239;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;
import irvine.oeis.LambdaSequence;

/**
 * A239248 Number of n X n 0..4 arrays with no element equal to one plus the sum of elements to its left or one plus the sum of the elements above it, modulo 5.
 * @author Gregory Morse
 */
public class A239248 extends LambdaSequence {

  /** Construct the sequence. */
  public A239248() {
    super(1, n -> DirectionalPrefixAvoidanceSequence.count(Math.toIntExact(n), Math.toIntExact(n), 5, 1, 1, -1, -1));
  }
}
