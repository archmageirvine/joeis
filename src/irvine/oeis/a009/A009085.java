package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009085 Expansion of e.g.f. cos(tanh(sin(x))), even powers only.
 * @author Sean A. Irvine
 */
public class A009085 extends EgfSequence {

  /** Construct the sequence. */
  public A009085() {
    super(0, 2, "cos(tanh(sin(x)))");
  }
}
