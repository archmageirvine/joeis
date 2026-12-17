package irvine.oeis.a307;

import irvine.oeis.gf.EgfSequence;

/**
 * A307879 Expansion of e.g.f. exp(4*x)*(sec(x) + tan(x)).
 *
 * E.g.f.: exp(4*x)*(sec(x) + tan(x))
 * @author Georg Fischer
 */
public class A307879 extends EgfSequence {

  /** Construct the sequence. */
  public A307879() {
    super(0, "exp((4*x))*(sec(x)+tan(x))");
  }
}
