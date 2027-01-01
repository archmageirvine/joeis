package irvine.oeis.a362;

import irvine.oeis.a363.A363000;

/**
 * A362998 a(n) = Sum_{k=0..2*n} R(2*n, k, 1) where R(n, k, x) = Sum_{u=0..k} ( Sum_{j=0..u} x^j * binomial(u, j) * (j + 1)^n ) / (u + 1).
 * @author Gregory Morse
 */
public class A362998 extends A363000 {

  /** Construct the sequence. */
  public A362998() {
    super(true, true, 2, 0);
  }
}
