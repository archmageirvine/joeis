package irvine.oeis.a251;

import irvine.oeis.gf.ImplicitBinomialKernelSum;

/**
 * A251180 G.f. satisfies: A(x) = Sum_{n&gt;=0} (A(x)^n + 2)^n * x^n / (1+2*x)^(n+1).
 * @author Gregory Morse
 */
public class A251180 extends ImplicitBinomialKernelSum {

  /** Construct the sequence. */
  public A251180() {
    super(2, 2);
  }
}
