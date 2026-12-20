package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009800 Expansion of tanh(sin(x)*x).
 * @author Sean A. Irvine
 */
public class A009800 extends EgfSequence {

  /** Construct the sequence. */
  public A009800() {
    super(0, 2, "tanh(sin(x)*x)");
  }
}
