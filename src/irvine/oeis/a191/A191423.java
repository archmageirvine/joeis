package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191423 Expansion of e.g.f.: (1+x+x^2+x^3)^x.
 *
 * E.g.f.: (1+x+x^2+x^3)^x
 * @author Georg Fischer
 */
public class A191423 extends EgfSequence {

  /** Construct the sequence. */
  public A191423() {
    super(0, "exp((log((((1+x)+(x^2))+(x^3)))*x))");
  }
}
