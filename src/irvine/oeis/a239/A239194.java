package irvine.oeis.a239;

import irvine.oeis.DirectionalPrefixAvoidanceSequence.Table;

/**
 * A239194 T(n,k)=Number of nXk 0..4 arrays with no element equal to the sum of elements to its left or the sum of the elements above it, modulo 5.
 * @author Gregory Morse
 */
public class A239194 extends Table {

  /** Construct the sequence. */
  public A239194() {
    super(5, 0, 0, -1, -1);
  }
}
