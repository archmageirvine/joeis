package irvine.oeis.a108;

import irvine.oeis.gf.EgfSequence;

/**
 * A108125 Expansion of e.g.f.: x/(1 - log(1+x)).
 *
 * E.g.f.: x/(1 - log(1+x))
 * @author Georg Fischer
 */
public class A108125 extends EgfSequence {

  /** Construct the sequence. */
  public A108125() {
    super(0, "x/(1-log((1+x)))");
  }
}
