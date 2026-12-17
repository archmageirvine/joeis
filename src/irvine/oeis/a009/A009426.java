package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009426 Expansion of log(1+x)/cos(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009426 extends EgfSequence {

  /** Construct the sequence. */
  public A009426() {
    super(0, "log(1+x)/cos(sinh(x))");
  }
}
