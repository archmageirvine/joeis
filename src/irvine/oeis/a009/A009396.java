package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009396 Expansion of log(1+tanh(x)*sin(x)).
 * @author Sean A. Irvine
 */
public class A009396 extends EgfSequence {

  /** Construct the sequence. */
  public A009396() {
    super(0, 2, "log(1+tanh(x)*sin(x))");
  }
}
