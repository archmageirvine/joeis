package irvine.oeis.a239;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;
import irvine.oeis.LambdaSequence;

/**
 * A239642 Number of n X n 0..3 arrays with no element equal to zero plus the sum of elements to its left or two plus the sum of the elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A239642 extends LambdaSequence {

  /** Construct the sequence. */
  public A239642() {
    super(1, n -> DirectionalPrefixAvoidanceSequence.count(Math.toIntExact(n), Math.toIntExact(n), 4, 0, 2, -1, -1));
  }
}
