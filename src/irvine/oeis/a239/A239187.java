package irvine.oeis.a239;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;
import irvine.oeis.LambdaSequence;

/**
 * A239187 Number of n X n 0..4 arrays with no element equal to the sum of elements to its left or the sum of the elements above it, modulo 5.
 * @author Gregory Morse
 */
public class A239187 extends LambdaSequence {

  /** Construct the sequence. */
  public A239187() {
    super(1, n -> DirectionalPrefixAvoidanceSequence.count(Math.toIntExact(n), Math.toIntExact(n), 5, 0, 0, -1, -1));
  }
}
