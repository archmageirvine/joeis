package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009407 Expansion of log(1+x)*cos(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009407 extends EgfSequence {

  /** Construct the sequence. */
  public A009407() {
    super(0, "log(1+x)*cos(sinh(x))");
  }
}
