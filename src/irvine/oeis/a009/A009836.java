package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009836 Expansion of tanh(x)*tan(tan(x)).
 * @author Sean A. Irvine
 */
public class A009836 extends EgfSequence {

  /** Construct the sequence. */
  public A009836() {
    super(0, 2, "tanh(x)*tan(tan(x))");
  }
}
