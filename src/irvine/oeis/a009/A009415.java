package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009415 Expansion of log(1+x)*cosh(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009415 extends EgfSequence {

  /** Construct the sequence. */
  public A009415() {
    super(0, "log(1+x)*cosh(tanh(x))");
  }
}
