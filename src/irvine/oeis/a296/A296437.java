package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296437 Expansion of e.g.f. log(1 + arcsinh(x))*exp(x).
 *
 * E.g.f.: log(1 + arcsinh(x))*exp(x)
 * @author Georg Fischer
 */
public class A296437 extends EgfSequence {

  /** Construct the sequence. */
  public A296437() {
    super(0, "log((1+asinh(x)))*exp(x)");
  }
}
