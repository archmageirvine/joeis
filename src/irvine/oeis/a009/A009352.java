package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009352 E.g.f: log(1+sinh(x))*cosh(x).
 * @author Sean A. Irvine
 */
public class A009352 extends EgfSequence {

  /** Construct the sequence. */
  public A009352() {
    super(0, "log(1+sinh(x))*cosh(x)");
  }
}
