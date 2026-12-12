package irvine.oeis.a239;

import irvine.oeis.DirectionalPrefixAvoidanceSequence.Table;

/**
 * A239340 T(n,k)=Number of nXk 0..3 arrays with no element equal to one plus the sum of elements to its left or three plus the sum of the elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A239340 extends Table {

  /** Construct the sequence. */
  public A239340() {
    super(4, 1, 3, -1, -1);
  }
}
