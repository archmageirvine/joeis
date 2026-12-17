package irvine.oeis.a307;

import irvine.oeis.gf.EgfSequence;

/**
 * A307878 Expansion of e.g.f. exp(3*x)*(sec(x) + tan(x)).
 *
 * E.g.f.: exp(3*x)*(sec(x) + tan(x))
 * @author Georg Fischer
 */
public class A307878 extends EgfSequence {

  /** Construct the sequence. */
  public A307878() {
    super(0, "exp((3*x))*(sec(x)+tan(x))");
  }
}
