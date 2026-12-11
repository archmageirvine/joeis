package irvine.oeis.a239;

import irvine.oeis.DirectionalPrefixAvoidanceSequence.Table;

/**
 * A239256 T(n,k)=Number of nXk 0..4 arrays with no element equal to one plus the sum of elements to its left or one plus the sum of the elements above it, modulo 5.
 * @author Gregory Morse
 */
public class A239256 extends Table {

  /** Construct the sequence. */
  public A239256() {
    super(5, 1, 1, -1, -1);
  }
}
