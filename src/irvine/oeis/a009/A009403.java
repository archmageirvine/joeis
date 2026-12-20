package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009403 Expansion of e.g.f. log(1 + tanh(x)^2), even powers only.
 * @author Sean A. Irvine
 */
public class A009403 extends EgfSequence {

  /** Construct the sequence. */
  public A009403() {
    super(0, 2, "log(1 + tanh(x)^2)");
  }
}
