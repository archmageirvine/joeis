package irvine.oeis.a238;

import irvine.oeis.DirectionalPrefixAvoidanceSequence.Table;

/**
 * A238775 T(n,k)=Number of nXk 0..3 arrays with no element equal to the sum modulo 4 of elements to its left or elements above it.
 * @author Gregory Morse
 */
public class A238775 extends Table {

  /** Construct the sequence. */
  public A238775() {
    super(4, 0, 0, -1, -1);
  }
}
