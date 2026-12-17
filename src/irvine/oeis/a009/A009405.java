package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009405 Expansion of e.g.f. log(1+x)*cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009405 extends EgfSequence {

  /** Construct the sequence. */
  public A009405() {
    super(0, "log(1+x)*cos(log(1+x))");
  }
}
