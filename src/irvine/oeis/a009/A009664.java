package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009664 Expansion of tan(sin(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009664 extends EgfSequence {

  /** Construct the sequence. */
  public A009664() {
    super(0, "tan(sin(x))*exp(x)");
  }
}
