package irvine.oeis.a119;

import irvine.oeis.gf.EgfSequence;

/**
 * A119881 Expansion of e.g.f. exp(3*x)*sech(x).
 *
 * E.g.f.: exp(3*x)*sech(x)
 * @author Georg Fischer
 */
public class A119881 extends EgfSequence {

  /** Construct the sequence. */
  public A119881() {
    super(0, "exp((3*x))*sech(x)");
  }
}
