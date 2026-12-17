package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009178 Expansion of cosh(x)*cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009178 extends EgfSequence {

  /** Construct the sequence. */
  public A009178() {
    super(0, "cosh(x)*cosh(log(1+x))");
  }
}
