package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009417 Expansion of log(1+x)*exp(sin(x)).
 * @author Sean A. Irvine
 */
public class A009417 extends EgfSequence {

  /** Construct the sequence. */
  public A009417() {
    super(0, "log(1+x)*exp(sin(x))");
  }
}
