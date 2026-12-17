package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009333 Expansion of log(1+sin(x))*cosh(x).
 * @author Sean A. Irvine
 */
public class A009333 extends EgfSequence {

  /** Construct the sequence. */
  public A009333() {
    super(0, "log(1+sin(x))*cosh(x)");
  }
}
