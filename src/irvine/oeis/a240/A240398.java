package irvine.oeis.a240;

import irvine.oeis.DirectionalPrefixAvoidanceSequence;

/**
 * A240398 Number of 6Xn 0..3 arrays with no element equal to zero plus the sum of elements to its left or one plus the sum of the elements above it or two plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240398 extends DirectionalPrefixAvoidanceSequence {

  /** Construct the sequence. */
  public A240398() {
    super(6, 4, 0, 1, 2, -1, true);
  }
}
