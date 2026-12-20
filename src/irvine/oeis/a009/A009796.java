package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009796 Expansion of tanh(sin(x))*tan(x).
 * @author Sean A. Irvine
 */
public class A009796 extends EgfSequence {

  /** Construct the sequence. */
  public A009796() {
    super(0, 2, "tanh(sin(x))*tan(x)");
  }
}
