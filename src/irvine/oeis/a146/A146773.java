package irvine.oeis.a146;

import irvine.math.z.Binomial;

/**
 * A146773 Triangle read by rows: expansion of p(x,n)=If[n == 0, 1, (x + 1)^n + 2^(n)*Sum[Binomial[n-m, m]*x^m*(1 + x^(n - 2*m)), {m, 1, n - 1}]].
 * @author Gregory Morse
 */
public class A146773 extends A146765 {

  /** Construct the sequence. */
  public A146773() {
    super(n -> n, (n, k) -> Binomial.binomial(n - k, k));
  }
}
