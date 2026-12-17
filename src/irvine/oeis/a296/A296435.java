package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296435 Expansion of e.g.f. log(1 + arcsinh(x)).
 *
 * E.g.f.: log(1 + arcsinh(x))
 * @author Georg Fischer
 */
public class A296435 extends EgfSequence {

  /** Construct the sequence. */
  public A296435() {
    super(0, "log((1+asinh(x)))");
  }
}
