package irvine.oeis.a370;

import irvine.oeis.gf.TriangularSupportSequence;

/**
 * A370015 Expansion of A(x) = Sum_{n&gt;=0} 2^(n*(n-1)/2) * (1 + 2^(2*n+1))/3 * x^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A370015 extends TriangularSupportSequence {

  /** Construct the sequence. */
  public A370015() {
    super(0, k -> quadraticWeight(k, 2));
  }
}
