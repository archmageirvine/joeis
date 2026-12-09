package irvine.oeis.a246;

import irvine.oeis.CoprimeTriangleSequence;

/**
 * A246429 List of c, where c is positive integer solutions of 1/a + 1/b = 1/c and a&gt;b&gt;c and gcd(a,b,c)=1, sorted by ascending a, then b.
 * sorted by ascending a, then b.
 * @author Gregory Morse
 */
public class A246429 extends CoprimeTriangleSequence {

  /** Construct the sequence. */
  public A246429() {
    super(Order.RECIPROCAL, Measure.RECIPROCAL_C);
  }
}
