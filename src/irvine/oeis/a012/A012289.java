package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012289 Expansion of e.g.f.: sech(sin(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012289 extends EgfSequence {

  /** Construct the sequence. */
  public A012289() {
    super(0, "sech((sin(x)*log(1+x)))");
  }
}
