package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009438 Expansion of e.g.f. log(1+x)/exp(tan(x)).
 * @author Sean A. Irvine
 */
public class A009438 extends EgfSequence {

  /** Construct the sequence. */
  public A009438() {
    super(0, "log(1+x)/exp(tan(x))");
  }
}
