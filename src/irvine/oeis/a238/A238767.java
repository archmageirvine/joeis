package irvine.oeis.a238;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;
import irvine.oeis.LambdaSequence;

/**
 * A238767 Number of n X n 0..3 arrays with no element equal to the sum modulo 4 of elements to its left or elements above it.
 * @author Gregory Morse
 */
public class A238767 extends LambdaSequence {

  /** Construct the sequence. */
  public A238767() {
    super(1, n -> DirectionalPrefixAvoidanceSequence.count(Math.toIntExact(n), Math.toIntExact(n), 4, 0, 0, -1, -1));
  }
}
