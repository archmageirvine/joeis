package irvine.oeis.a238;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;
import irvine.oeis.LambdaSequence;

/**
 * A238719 Number of n X n 0..2 arrays with no element equal to the sum modulo 3 of elements to its left or elements above it.
 * @author Gregory Morse
 */
public class A238719 extends LambdaSequence {

  /** Construct the sequence. */
  public A238719() {
    super(1, n -> DirectionalPrefixAvoidanceSequence.count(Math.toIntExact(n), Math.toIntExact(n), 3, 0, 0, -1, -1));
  }
}
