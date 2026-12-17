package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009452 Expansion of e.g.f.: sin(log(1+tan(x))).
 * @author Sean A. Irvine
 */
public class A009452 extends EgfSequence {

  /** Construct the sequence. */
  public A009452() {
    super(0, "sin(log(1+tan(x)))");
  }
}
