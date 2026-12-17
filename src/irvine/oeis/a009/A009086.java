package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009086 Expansion of e.g.f. cos(tanh(tan(x))), even powers only.
 * @author Sean A. Irvine
 */
public class A009086 extends EgfSequence {

  /** Construct the sequence. */
  public A009086() {
    super(0, 2, "cos(tanh(tan(x)))");
  }
}
