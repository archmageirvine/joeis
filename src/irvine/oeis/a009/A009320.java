package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009320 Expansion of log(1+log(1+x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009320 extends EgfSequence {

  /** Construct the sequence. */
  public A009320() {
    super(0, "log(1+(log(1+x)*cosh(x)))");
  }
}
