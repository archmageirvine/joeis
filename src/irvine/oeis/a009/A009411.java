package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009411 Expansion of log(1+x)*cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009411 extends EgfSequence {

  /** Construct the sequence. */
  public A009411() {
    super(0, "log(1+x)*cosh(log(1+x))");
  }
}
