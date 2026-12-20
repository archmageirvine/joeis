package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009812 Expansion of tanh(tan(x))*tan(x).
 * @author Sean A. Irvine
 */
public class A009812 extends EgfSequence {

  /** Construct the sequence. */
  public A009812() {
    super(0, 2, "tanh(tan(x))*tan(x)");
  }
}
