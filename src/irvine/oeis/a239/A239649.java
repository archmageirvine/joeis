package irvine.oeis.a239;

import irvine.oeis.DirectionalPrefixAvoidanceSequence.Table;

/**
 * A239649 T(n,k)=Number of nXk 0..3 arrays with no element equal to zero plus the sum of elements to its left or two plus the sum of the elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A239649 extends Table {

  /** Construct the sequence. */
  public A239649() {
    super(4, 0, 2, -1, -1);
  }
}
