package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009801 E.g.f. tanh(sin(x)*sin(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009801 extends EgfSequence {

  /** Construct the sequence. */
  public A009801() {
    super(0, 2, "tanh(sin(x)*sin(x))");
  }
}
