package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009835 Expansion of tanh(x)*tan(sin(x)).
 * @author Sean A. Irvine
 */
public class A009835 extends EgfSequence {

  /** Construct the sequence. */
  public A009835() {
    super(0, 2, "tanh(x)*tan(sin(x))");
  }
}
