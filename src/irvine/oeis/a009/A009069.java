package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009069 Expansion of e.g.f. cos(tan(tanh(x))), even terms only.
 * @author Sean A. Irvine
 */
public class A009069 extends EgfSequence {

  /** Construct the sequence. */
  public A009069() {
    super(0, 2, "cos(tan(tanh(x)))");
  }
}
