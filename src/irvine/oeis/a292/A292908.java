package irvine.oeis.a292;

import irvine.oeis.gf.EgfSequence;

/**
 * A292908 Expansion of e.g.f. exp(x^3 * exp(-x)).
 *
 * E.g.f.: exp(x^3 * exp(-x))
 * @author Georg Fischer
 */
public class A292908 extends EgfSequence {

  /** Construct the sequence. */
  public A292908() {
    super(0, "exp(((x^3)*exp((-x))))");
  }
}
