package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009272 Expansion of e.g.f. exp(tanh(x)*tan(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009272 extends EgfSequence {

  /** Construct the sequence. */
  public A009272() {
    super(0, 2, "exp((tanh(x)*tan(x)))");
  }
}
