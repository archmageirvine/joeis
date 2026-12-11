package irvine.oeis.a238;

import irvine.oeis.DirectionalPrefixAvoidanceSequence.Table;

/**
 * A238997 T(n,k)=Number of nXk 0..3 arrays with no element equal to two plus the sum of elements to its left or two plus the sum of the elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A238997 extends Table {

  /** Construct the sequence. */
  public A238997() {
    super(4, 2, 2, -1, -1);
  }
}
