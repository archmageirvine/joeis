package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012282 Expansion of e.g.f.: tan(sin(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012282 extends EgfSequence {

  /** Construct the sequence. */
  public A012282() {
    super(0, "tan((sin(x)*log(1+x)))");
  }
}
