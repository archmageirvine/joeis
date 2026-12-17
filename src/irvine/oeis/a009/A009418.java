package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009418 Expansion of log(1+x)*exp(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009418 extends EgfSequence {

  /** Construct the sequence. */
  public A009418() {
    super(0, "log(1+x)*exp(sinh(x))");
  }
}
