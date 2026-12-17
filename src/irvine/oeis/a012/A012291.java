package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012291 Expansion of e.g.f. arcsinh(sin(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A012291 extends EgfSequence {

  /** Construct the sequence. */
  public A012291() {
    super(0, "asinh((sin(x)*exp(x)))");
  }
}
