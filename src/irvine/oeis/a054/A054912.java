package irvine.oeis.a054;

import irvine.oeis.gf.EgfSequence;

/**
 * A054912 Expansion of e.g.f.: sqrt(exp(5*x)/(2-exp(x))).
 * @author Georg Fischer
 */
public class A054912 extends EgfSequence {

  /** Construct the sequence. */
  public A054912() {
    super(0, "sqrt(exp(5*x)/(2-exp(x)))");
  }
}
