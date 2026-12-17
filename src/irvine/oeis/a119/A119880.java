package irvine.oeis.a119;

import irvine.oeis.gf.EgfSequence;

/**
 * A119880 Expansion of e.g.f. exp(2x)*sech(x).
 *
 * E.g.f.: exp(2*x)*sech(x)
 * @author Georg Fischer
 */
public class A119880 extends EgfSequence {

  /** Construct the sequence. */
  public A119880() {
    super(0, "exp((2*x))*sech(x)");
  }
}
