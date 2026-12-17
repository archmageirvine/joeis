package irvine.oeis.a345;

import irvine.oeis.gf.EgfSequence;

/**
 * A345103 a(n) = 1 + 4 * Sum_{k=0..n-1} binomial(n,k) * a(k) * a(n-k-1).
 * @author Georg Fischer
 */
public class A345103 extends EgfSequence {

  /** Construct the sequence. */
  public A345103() {
    super(0, "exp(x)/sqrt(9-8*exp(x))");
  }
}
