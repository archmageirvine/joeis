package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009460 Expansion of e.g.f.: sin(log(1+x))/cosh(x).
 * @author Sean A. Irvine
 */
public class A009460 extends EgfSequence {

  /** Construct the sequence. */
  public A009460() {
    super(0, "sin(log(1+x))/cosh(x)");
  }
}
