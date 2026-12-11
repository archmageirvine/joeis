package irvine.oeis.a238;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;

/**
 * A238725 Number of nX7 0..2 arrays with no element equal to the sum modulo 3 of elements to its left or elements above it.
 * @author Gregory Morse
 */
public class A238725 extends DirectionalPrefixAvoidanceSequence {

  /** Construct the sequence. */
  public A238725() {
    super(7, 3, 0, 0, -1, -1, false);
  }
}
