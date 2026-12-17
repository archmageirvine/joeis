package irvine.oeis.a366;

import irvine.oeis.gf.EgfSequence;

/**
 * A366199 Expansion of e.g.f. exp(4*(exp(x) - 1) + 2*x).
 * @author Georg Fischer
 */
public class A366199 extends EgfSequence {

  /** Construct the sequence. */
  public A366199() {
    super(0, "exp((((4*x^0)*(exp(x)-1))+(2*x)))");
  }
}
