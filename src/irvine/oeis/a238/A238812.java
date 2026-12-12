package irvine.oeis.a238;

import irvine.oeis.DirectionalPrefixAvoidanceSequence.Table;

/**
 * A238812 T(n,k)=Number of nXk 0..2 arrays with no element equal to one plus the sum of elements to its left or one plus the sum of the elements above it, modulo 3.
 * @author Gregory Morse
 */
public class A238812 extends Table {

  /** Construct the sequence. */
  public A238812() {
    super(3, 1, 1, -1, -1);
  }
}
