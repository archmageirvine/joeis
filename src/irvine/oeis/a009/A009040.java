package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009040 Expansion of E.g.f. cos(sin(tanh(x))), even powers only.
 * @author Sean A. Irvine
 */
public class A009040 extends EgfSequence {

  /** Construct the sequence. */
  public A009040() {
    super(0, 2, "cos(sin(tanh(x)))");
  }
}
