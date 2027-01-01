package irvine.oeis.a247;

import irvine.math.function.Functions;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A247032 G.f.: 1 = Sum_{n&gt;=0} a(n) * x^n * Sum_{k=0..n} C(n,k)^3 * (-x)^k.
 * @author Gregory Morse
 */
public class A247032 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A247032() {
    // The example and PARI program use n + 1 in the binomial.
    super((n, k) -> n - k + 1, (n, k) -> k, (n, k) -> Functions.BINOMIAL.z(n - k + 1, k).square().multiply((k & 1) == 0 ? -1 : 1));
  }
}
