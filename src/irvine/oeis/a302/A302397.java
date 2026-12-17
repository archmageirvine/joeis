package irvine.oeis.a302;

import irvine.oeis.gf.EgfSequence;

/**
 * A302397 Expansion of e.g.f. 1/(1 + x*exp(x)).
 *
 * E.g.f.: 1/(1 + x*exp(x))
 * @author Georg Fischer
 */
public class A302397 extends EgfSequence {

  /** Construct the sequence. */
  public A302397() {
    super(0, "1/(1+(x*exp(x)))");
  }
}
