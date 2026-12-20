package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009444 E.g.f. log(1 + x*exp(-x)).
 * @author Sean A. Irvine
 */
public class A009444 extends EgfSequence {

  /** Construct the sequence. */
  public A009444() {
    super(0, "log(1 + x*exp(-x))");
  }
}
