package irvine.oeis.a201;

import irvine.oeis.gf.EgfSequence;

/**
 * A201365 Expansion of e.g.f. exp(x) / (5 - 4*exp(x)).
 * @author Georg Fischer
 */
public class A201365 extends EgfSequence {

  /** Construct the sequence. */
  public A201365() {
    super(0, "exp(x)/(5-4*exp(x))");
  }
}
