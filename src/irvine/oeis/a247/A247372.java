package irvine.oeis.a247;

import irvine.oeis.CoprimeTriangleSequence;

/**
 * A247372 List of b, where b is positive integer solutions of 1/a + 1/b = 1/c and a&gt;b&gt;c and gcd(a,b,c)=1, sorted by ascending a, then b.
 * sorted by ascending a, then b.
 * @author Gregory Morse
 */
public class A247372 extends CoprimeTriangleSequence {

  /** Construct the sequence. */
  public A247372() {
    super(Order.RECIPROCAL, Measure.RECIPROCAL_B);
  }
}
