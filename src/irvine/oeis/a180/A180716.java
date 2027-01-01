package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A180716 G.f.: 1 = Sum_{n&gt;=0} a(n)*x^n * Sum_{k=0..n+1} C(n+1,k)^2*(-x)^k.
 * @author Gregory Morse
 */
public class A180716 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A180716() {
    super((n, k) -> n - k + 1, (n, k) -> k, (n, k) -> Functions.BINOMIAL.z(n - k + 1, k).multiply((k & 1) == 0 ? -1 : 1));
  }
}
