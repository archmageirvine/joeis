package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009276 E.g.f. exp(tanh(x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A009276 extends EgfSequence {

  /** Construct the sequence. */
  public A009276() {
    super(0, "exp(tanh(x)/exp(x))");
  }
}
