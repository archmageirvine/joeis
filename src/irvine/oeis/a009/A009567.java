package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009567 Expansion of e.g.f.: sinh(log(1 + sin(x))).
 * @author Sean A. Irvine
 */
public class A009567 extends EgfSequence {

  /** Construct the sequence. */
  public A009567() {
    super(0, "sinh(log(1+sin(x)))");
  }
}
