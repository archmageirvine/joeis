package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009282 Expansion of e.g.f.: exp(x + sin(x)).
 * @author Sean A. Irvine
 */
public class A009282 extends EgfSequence {

  /** Construct the sequence. */
  public A009282() {
    super(0, "exp((x+sin(x)))");
  }
}
