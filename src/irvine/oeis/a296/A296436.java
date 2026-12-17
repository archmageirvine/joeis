package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296436 Expansion of e.g.f. log(1 + arcsin(x))*exp(x).
 *
 * E.g.f.: log(1 + arcsin(x))*exp(x)
 * @author Georg Fischer
 */
public class A296436 extends EgfSequence {

  /** Construct the sequence. */
  public A296436() {
    super(0, "log((1+asin(x)))*exp(x)");
  }
}
