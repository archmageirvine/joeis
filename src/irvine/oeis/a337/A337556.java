package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337556 a(0) = 1; a(n) = (1/3) * Sum_{k=1..n} binomial(n,k) * (4^k-1) * a(n-k).
 *
 * E.g.f.: 3 / (3 + exp(x) - exp(4*x))
 * @author Georg Fischer
 */
public class A337556 extends EgfSequence {

  /** Construct the sequence. */
  public A337556() {
    super(0, "3/((3+exp(x))-exp((4*x)))");
  }
}
