package irvine.oeis.a365;

import irvine.oeis.gf.EgfSequence;

/**
 * A365782 Expansion of e.g.f. 1 / (3 - 2 * exp(2*x))^(1/4).
 * @author Georg Fischer
 */
public class A365782 extends EgfSequence {

  /** Construct the sequence. */
  public A365782() {
    super(0, "1/exp((log(((3*x^0)-((2*x^0)*exp((2*x)))))*(1/(4*x^0))))");
  }
}
