package irvine.oeis.a297;

import irvine.oeis.gf.EgfSequence;

/**
 * A297009 Expansion of e.g.f. arcsin(x*exp(x)).
 *
 * E.g.f.: arcsin(x*exp(x))
 * @author Georg Fischer
 */
public class A297009 extends EgfSequence {

  /** Construct the sequence. */
  public A297009() {
    super(0, "asin((x*exp(x)))");
  }
}
