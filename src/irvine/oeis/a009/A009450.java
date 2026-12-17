package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009450 Expansion of e.g.f.: sin(log(1+sin(x))).
 * @author Sean A. Irvine
 */
public class A009450 extends EgfSequence {

  /** Construct the sequence. */
  public A009450() {
    super(0, "sin(log(1+sin(x)))");
  }
}
