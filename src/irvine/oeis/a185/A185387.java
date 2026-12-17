package irvine.oeis.a185;

import irvine.oeis.gf.EgfSequence;

/**
 * A185387 Expansion of e.g.f. exp(x)+log(1/(1-x)).
 *
 * E.g.f.: exp(x)+log(1/(1-x))
 * @author Georg Fischer
 */
public class A185387 extends EgfSequence {

  /** Construct the sequence. */
  public A185387() {
    super(0, "exp(x)+log((1/(1-x)))");
  }
}
