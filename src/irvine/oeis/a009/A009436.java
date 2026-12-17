package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009436 Expansion of e.g.f. log(1+x)/exp(sin(x)).
 * @author Sean A. Irvine
 */
public class A009436 extends EgfSequence {

  /** Construct the sequence. */
  public A009436() {
    super(0, "log(1+x)/exp(sin(x))");
  }
}
