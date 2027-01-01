package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A328006 Expansion of e.g.f. 1 / (1 - Sum_{k&gt;=1} binomial(2*k,k) * x^k / (k + 1)!).
 * @author Gregory Morse
 */
public class A328006 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A328006() {
    super((n, k) -> n, (n, k) -> k, (n, k) -> Functions.CATALAN.z(k));
  }
}
