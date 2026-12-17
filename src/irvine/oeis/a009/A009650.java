package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009650 Expansion of tan(log(1+x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009650 extends EgfSequence {

  /** Construct the sequence. */
  public A009650() {
    super(0, "tan((log(1+x)*cosh(x)))");
  }
}
