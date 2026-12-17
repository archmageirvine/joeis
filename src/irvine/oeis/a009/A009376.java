package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009376 Expansion of log(1 + tan(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009376 extends EgfSequence {

  /** Construct the sequence. */
  public A009376() {
    super(0, "log(1+(tan(x)*exp(x)))");
  }
}
