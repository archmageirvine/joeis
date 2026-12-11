package irvine.oeis.a238;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;

/**
 * A238774 Number of nX7 0..3 arrays with no element equal to the sum modulo 4 of elements to its left or elements above it.
 * @author Gregory Morse
 */
public class A238774 extends DirectionalPrefixAvoidanceSequence {

  /** Construct the sequence. */
  public A238774() {
    super(7, 4, 0, 0, -1, -1, false);
  }
}
