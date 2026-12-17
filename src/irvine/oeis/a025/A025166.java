package irvine.oeis.a025;

import irvine.oeis.gf.EgfSequence;

/**
 * A025166 Expansion of e.g.f. -exp(-x/(1-2*x))/(1-2*x).
 * @author Sean A. Irvine
 */
public class A025166 extends EgfSequence {

  /** Construct the sequence. */
  public A025166() {
    super(0, "-exp(-x/(1-2*x))/(1-2*x)");
  }
}
