package irvine.oeis.a370;

import irvine.oeis.gf.TriangularSupportSequence;

/**
 * A370335 Expansion of Sum_{n&gt;=0} 5^n * (2*4^n + 1)/3 * x^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A370335 extends TriangularSupportSequence {

  /** Construct the sequence. */
  public A370335() {
    super(0, k -> scaled(k, 5));
  }
}
