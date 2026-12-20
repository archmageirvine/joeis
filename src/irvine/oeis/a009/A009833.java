package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009833 Expansion of tanh(x)*sin(sin(x)).
 * @author Sean A. Irvine
 */
public class A009833 extends EgfSequence {

  /** Construct the sequence. */
  public A009833() {
    super(0, 2, "tanh(x)*sin(sin(x))");
  }
}
