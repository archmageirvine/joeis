package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009717 Expansion of e.g.f. tan(tanh(x))*sin(x) (even powers only).
 * @author Sean A. Irvine
 */
public class A009717 extends EgfSequence {

  /** Construct the sequence. */
  public A009717() {
    super(0, 2, "tan(tanh(x))*sin(x)");
  }
}
