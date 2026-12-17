package irvine.oeis.a190;

import irvine.oeis.gf.EgfSequence;

/**
 * A190010 E.g.f. exp(tan(x)+tan(x)^2+tan(x)^3).
 *
 * E.g.f.: exp(tan(x)+tan(x)^2+tan(x)^3)
 * @author Georg Fischer
 */
public class A190010 extends EgfSequence {

  /** Construct the sequence. */
  public A190010() {
    super(0, "exp(((tan(x)+(tan(x)^2))+(tan(x)^3)))");
  }
}
