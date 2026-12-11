package irvine.oeis.a238;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;
import irvine.oeis.LambdaSequence;

/**
 * A238805 Number of n X n 0..2 arrays with no element equal to one plus the sum of elements to its left or one plus the sum of the elements above it, modulo 3.
 * @author Gregory Morse
 */
public class A238805 extends LambdaSequence {

  /** Construct the sequence. */
  public A238805() {
    super(1, n -> DirectionalPrefixAvoidanceSequence.count(Math.toIntExact(n), Math.toIntExact(n), 3, 1, 1, -1, -1));
  }
}
