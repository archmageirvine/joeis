package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009629 Expansion of sinh(x)/cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009629 extends EgfSequence {

  /** Construct the sequence. */
  public A009629() {
    super(0, "sinh(x)/cos(log(1+x))");
  }
}
