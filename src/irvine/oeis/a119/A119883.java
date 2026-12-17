package irvine.oeis.a119;

import irvine.oeis.gf.EgfSequence;

/**
 * A119883 Expansion of E.g.f. (1 + 2*x + x^2/2) * sech(x).
 *
 * E.g.f.: (1 + 2*x + x^2/2) * sech(x)
 * @author Georg Fischer
 */
public class A119883 extends EgfSequence {

  /** Construct the sequence. */
  public A119883() {
    super(0, "((1+(2*x))+((x^2)/2))*sech(x)");
  }
}
