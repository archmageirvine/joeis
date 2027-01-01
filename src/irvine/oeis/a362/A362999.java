package irvine.oeis.a362;

import irvine.oeis.a363.A363000;

/**
 * A362999 a(n) = denominator(R(2*n + 1, 2*n + 1, 1)) where R(n, k, x) = Sum_{u=0..k} ( Sum_{j=0..u} x^j * binomial(u, j) * (j + 1)^n ) / (u + 1).
 * @author Gregory Morse
 */
public class A362999 extends A363000 {

  /** Construct the sequence. */
  public A362999() {
    super(false, false, 2, 1);
  }
}
