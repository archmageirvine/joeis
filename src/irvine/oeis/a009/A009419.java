package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009419 Expansion of log(1+x)*exp(tan(x)).
 * @author Sean A. Irvine
 */
public class A009419 extends EgfSequence {

  /** Construct the sequence. */
  public A009419() {
    super(0, "log(1+x)*exp(tan(x))");
  }
}
