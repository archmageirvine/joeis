package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009227 Expansion of e.g.f.: exp(sinh(x))/exp(x).
 * @author Sean A. Irvine
 */
public class A009227 extends EgfSequence {

  /** Construct the sequence. */
  public A009227() {
    super(0, "exp(sinh(x))/exp(x)");
  }
}
