package irvine.oeis.a238;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;
import irvine.oeis.LambdaSequence;

/**
 * A238990 Number of n X n 0..3 arrays with no element equal to two plus the sum of elements to its left or two plus the sum of the elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A238990 extends LambdaSequence {

  /** Construct the sequence. */
  public A238990() {
    super(1, n -> DirectionalPrefixAvoidanceSequence.count(Math.toIntExact(n), Math.toIntExact(n), 4, 2, 2, -1, -1));
  }
}
