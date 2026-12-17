package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009238 Expansion of e.g.f. exp(tan(sin(x))).
 * @author Sean A. Irvine
 */
public class A009238 extends EgfSequence {

  /** Construct the sequence. */
  public A009238() {
    super(0, "exp(tan(sin(x)))");
  }
}
