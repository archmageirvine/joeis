package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009280 Expansion of exp(x)*cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009280 extends EgfSequence {

  /** Construct the sequence. */
  public A009280() {
    super(0, "exp(x)*cos(log(1+x))");
  }
}
