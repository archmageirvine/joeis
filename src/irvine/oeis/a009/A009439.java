package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009439 Expansion of e.g.f. log(1+x)/exp(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009439 extends EgfSequence {

  /** Construct the sequence. */
  public A009439() {
    super(0, "log(1+x)/exp(tanh(x))");
  }
}
