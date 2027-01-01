package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A217042 G.f.: 1 = Sum_{n&gt;=0} a(n) * x^n * Sum_{k=0..2*n+1} binomial(2*n+1,k)^2 * (-x)^k.
 * @author Gregory Morse
 */
public class A217042 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A217042() {
    super((n, k) -> 2 * (n - k) + 1, (n, k) -> k, (n, k) -> Functions.BINOMIAL.z(2 * (n - k) + 1, k).multiply((k & 1) == 0 ? -1 : 1));
  }
}
