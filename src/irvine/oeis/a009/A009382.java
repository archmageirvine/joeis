package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009382 Expansion of e.g.f.: log(1+tan(x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A009382 extends EgfSequence {

  /** Construct the sequence. */
  public A009382() {
    super(0, "log(1+(tan(x)/exp(x)))");
  }
}
