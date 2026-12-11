package irvine.oeis.a239;

import irvine.oeis.DirectionalPrefixAvoidanceSequence.Table;

/**
 * A239405 T(n,k)=Number of nXk 0..3 arrays with no element equal to one plus the sum of elements to its left or two plus the sum of the elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A239405 extends Table {

  /** Construct the sequence. */
  public A239405() {
    super(4, 1, 2, -1, -1);
  }
}
