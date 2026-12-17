package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009339 Expansion of log(1+sin(x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009339 extends EgfSequence {

  /** Construct the sequence. */
  public A009339() {
    super(0, "log(1+(sin(x)*cosh(x)))");
  }
}
