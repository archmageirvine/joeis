package irvine.oeis.a146;

import irvine.math.z.Binomial;

/**
 * A146771 Triangle read by rows: expansion of p(x,n)=If[n == 0, 1, (x + 1)^n + 2^(n-2)*Sum[Binomial[n-m, m]*x^m*(1 + x^(n - 2*m)), {m, 1, n - 1}]].
 * @author Gregory Morse
 */
public class A146771 extends A146765 {

  /** Construct the sequence. */
  public A146771() {
    super(n -> n - 2, (n, k) -> Binomial.binomial(n - k, k));
  }
}
