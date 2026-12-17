package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009029 Expansion of cos(log(1+x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009029 extends EgfSequence {

  /** Construct the sequence. */
  public A009029() {
    super(0, "cos((log(1+x)*cosh(x)))");
  }
}
