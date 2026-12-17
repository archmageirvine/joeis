package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009089 Expansion of e.g.f. cos(tanh(x))/cos(x), even powers only.
 * @author Sean A. Irvine
 */
public class A009089 extends EgfSequence {

  /** Construct the sequence. */
  public A009089() {
    super(0, 2, "cos(tanh(x))/cos(x)");
  }
}
