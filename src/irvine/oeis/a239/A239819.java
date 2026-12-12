package irvine.oeis.a239;

import irvine.oeis.DirectionalPrefixAvoidanceSequence.Table;

/**
 * A239819 T(n,k)=Number of nXk 0..3 arrays with no element equal to zero plus the sum of elements to its left or one plus the sum of the elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A239819 extends Table {

  /** Construct the sequence. */
  public A239819() {
    super(4, 0, 1, -1, -1);
  }
}
