package irvine.oeis.a291;

import irvine.oeis.a290.A290694;

/**
 * A291447 Triangle read by rows, numerators of coefficients (in rising powers) of rational polynomials P(n, x) such that Integral_{x=0..1} P'(n, x) = BernoulliMedian(n).
 * @author Gregory Morse
 */
public class A291447 extends A290694 {

  /** Construct the sequence. */
  public A291447() {
    super(true, true);
  }
}
