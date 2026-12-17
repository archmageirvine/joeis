package irvine.oeis.a345;

import irvine.oeis.gf.EgfSequence;

/**
 * A345102 a(n) = 1 + 3 * Sum_{k=0..n-1} binomial(n,k) * a(k) * a(n-k-1).
 * @author Georg Fischer
 */
public class A345102 extends EgfSequence {

  /** Construct the sequence. */
  public A345102() {
    super(0, "exp(x)/sqrt(7-6*exp(x))");
  }
}
