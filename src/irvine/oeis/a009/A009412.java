package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009412 Expansion of log(1+x)*cosh(sin(x)).
 * @author Sean A. Irvine
 */
public class A009412 extends EgfSequence {

  /** Construct the sequence. */
  public A009412() {
    super(0, "log(1+x)*cosh(sin(x))");
  }
}
