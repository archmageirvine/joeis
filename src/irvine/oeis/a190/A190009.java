package irvine.oeis.a190;

import irvine.oeis.gf.EgfSequence;

/**
 * A190009 E.g.f.: exp(tan(x) + tan(x)^2).
 *
 * E.g.f.: exp(tan(x) + tan(x)^2)
 * @author Georg Fischer
 */
public class A190009 extends EgfSequence {

  /** Construct the sequence. */
  public A190009() {
    super(0, "exp((tan(x)+(tan(x)^2)))");
  }
}
