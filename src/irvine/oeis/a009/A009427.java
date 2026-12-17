package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009427 Expansion of e.g.f. log(1+x)/cos(tan(x)).
 * @author Sean A. Irvine
 */
public class A009427 extends EgfSequence {

  /** Construct the sequence. */
  public A009427() {
    super(0, "log(1+x)/cos(tan(x))");
  }
}
