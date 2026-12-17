package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009431 Expansion of log(1+x)/cosh(sin(x)).
 * @author Sean A. Irvine
 */
public class A009431 extends EgfSequence {

  /** Construct the sequence. */
  public A009431() {
    super(0, "log(1+x)/cosh(sin(x))");
  }
}
