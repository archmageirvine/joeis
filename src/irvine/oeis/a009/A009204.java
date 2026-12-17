package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009204 Expansion of e.g.f. exp(sin(tanh(x))).
 * @author Sean A. Irvine
 */
public class A009204 extends EgfSequence {

  /** Construct the sequence. */
  public A009204() {
    super(0, "exp(sin(tanh(x)))");
  }
}
