package irvine.oeis.a370;

import irvine.oeis.gf.TriangularSupportSequence;

/**
 * A370018 Expansion of Sum_{n&gt;=0} (-4)^n * (2*4^n + 1)/3 * x^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A370018 extends TriangularSupportSequence {

  /** Construct the sequence. */
  public A370018() {
    super(0, k -> scaled(k, -4));
  }
}
