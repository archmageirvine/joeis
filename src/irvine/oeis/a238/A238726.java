package irvine.oeis.a238;

import irvine.oeis.DirectionalPrefixAvoidanceSequence.Table;

/**
 * A238726 T(n,k)=Number of nXk 0..2 arrays with no element equal to the sum modulo 3 of elements to its left or elements above it.
 * @author Gregory Morse
 */
public class A238726 extends Table {

  /** Construct the sequence. */
  public A238726() {
    super(3, 0, 0, -1, -1);
  }
}
