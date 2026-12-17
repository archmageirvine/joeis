package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009739 E.g.f. tan(x)*exp(x).
 * @author Sean A. Irvine
 */
public class A009739 extends EgfSequence {

  /** Construct the sequence. */
  public A009739() {
    super(0, "exp(x)*tan(x)");
  }
}
