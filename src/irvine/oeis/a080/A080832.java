package irvine.oeis.a080;

import irvine.oeis.gf.EgfSequence;

/**
 * A080832 Expansion of e.g.f. exp(x) * (sec(exp(x) - 1))^2.
 *
 * E.g.f.: exp(x) * (sec(exp(x) - 1))^2
 * @author Georg Fischer
 */
public class A080832 extends EgfSequence {

  /** Construct the sequence. */
  public A080832() {
    super(0, "exp(x)*(sec((exp(x)-1))^2)");
  }
}
