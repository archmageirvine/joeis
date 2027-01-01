package irvine.oeis.a336;

import irvine.oeis.a285.A285866;

/**
 * A336454 a(n) = denominator(2^n*Sum_{k=0..n} binomial(n, k)*Bernoulli(k, 1/2)*x^(n-k)).
 * @author Gregory Morse
 */
public class A336454 extends A285866 {

  /** Construct the sequence. */
  public A336454() {
    super(true);
  }
}
