package irvine.oeis.a238;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;

/**
 * A238772 Number of nX5 0..3 arrays with no element equal to the sum modulo 4 of elements to its left or elements above it.
 * @author Gregory Morse
 */
public class A238772 extends DirectionalPrefixAvoidanceSequence {

  /** Construct the sequence. */
  public A238772() {
    super(5, 4, 0, 0, -1, -1, false);
  }
}
