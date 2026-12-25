package irvine.oeis.a251;

import irvine.oeis.gf.ImplicitBinomialKernelSum;

/**
 * A251177 G.f. satisfies: A(x) = Sum_{n&gt;=0} (A(x)^n - 1)^n * x^n / (1-x)^(n+1).
 * @author Gregory Morse
 */
public class A251177 extends ImplicitBinomialKernelSum {

  /** Construct the sequence. */
  public A251177() {
    super(-1, -1);
  }
}
