package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009428 Expansion of e.g.f. log(1+x)/cos(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009428 extends EgfSequence {

  /** Construct the sequence. */
  public A009428() {
    super(0, "log(1+x)/cos(tanh(x))");
  }
}
