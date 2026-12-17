package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296439 Expansion of e.g.f. log(1 + arctanh(x))*exp(x).
 *
 * E.g.f.: log(1 + arctanh(x))*exp(x)
 * @author Georg Fischer
 */
public class A296439 extends EgfSequence {

  /** Construct the sequence. */
  public A296439() {
    super(0, "log((1+atanh(x)))*exp(x)");
  }
}
