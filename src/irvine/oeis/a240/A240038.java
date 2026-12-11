package irvine.oeis.a240;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;

/**
 * A240038 Number of nX7 0..2 arrays with no element equal to zero plus the sum of elements to its left or zero plus the sum of elements above it or zero plus the sum of the elements diagonally to its northwest, modulo 3.
 * @author Gregory Morse
 */
public class A240038 extends DirectionalPrefixAvoidanceSequence {

  /** Construct the sequence. */
  public A240038() {
    super(7, 3, 0, 0, 0, -1, false);
  }
}
