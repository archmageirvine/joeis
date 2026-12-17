package irvine.oeis.a376;

import irvine.oeis.gf.EgfSequence;

/**
 * A376551 This sequence satisfies: n = Sum_{k=0..n} ((-n)^(n - k)*binomial(n, k)*a(k)).
 * @author Georg Fischer
 */
public class A376551 extends EgfSequence {

  /** Construct the sequence. */
  public A376551() {
    super(0, "((x*exp(x))*exp((x*exp(x))))*(x+1)");
  }
}
