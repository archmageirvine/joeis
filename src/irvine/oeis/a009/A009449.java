package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009449 Expansion of e.g.f.: sin(log(1+log(1+x))).
 * @author Sean A. Irvine
 */
public class A009449 extends EgfSequence {

  /** Construct the sequence. */
  public A009449() {
    super(0, "sin(log(1+log(1+x)))");
  }
}
