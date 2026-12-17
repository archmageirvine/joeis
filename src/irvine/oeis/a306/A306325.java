package irvine.oeis.a306;

import irvine.oeis.gf.EgfSequence;

/**
 * A306325 Expansion of e.g.f. log(1 + exp(x)*x*(1 + 7*x + 6*x^2 + x^3)).
 * @author Georg Fischer
 */
public class A306325 extends EgfSequence {

  /** Construct the sequence. */
  public A306325() {
    super(0, "log(1+exp(x)*x*(1+7*x+6*x^2+x^3))");
  }
}
