package irvine.oeis.a189;

import irvine.oeis.gf.EgfSequence;

/**
 * A189238 Expansion of e.g.f. x/cos(x)*exp(x/cos(x)).
 *
 * E.g.f.: x/cos(x)*exp(x/cos(x))
 * @author Georg Fischer
 */
public class A189238 extends EgfSequence {

  /** Construct the sequence. */
  public A189238() {
    super(1, "(x/cos(x))*exp((x/cos(x)))");
  }
}
