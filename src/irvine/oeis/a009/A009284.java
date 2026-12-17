package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009284 Expansion of e.g.f. exp(x + tan(x)).
 * @author Sean A. Irvine
 */
public class A009284 extends EgfSequence {

  /** Construct the sequence. */
  public A009284() {
    super(0, "exp((x+tan(x)))");
  }
}
