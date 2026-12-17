package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009731 Expansion of tan(x)*cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009731 extends EgfSequence {

  /** Construct the sequence. */
  public A009731() {
    super(0, "cosh(log(1+x))*tan(x)");
  }
}
