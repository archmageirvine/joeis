package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009351 Expansion of log(1+sinh(x))*cos(x).
 * @author Sean A. Irvine
 */
public class A009351 extends EgfSequence {

  /** Construct the sequence. */
  public A009351() {
    super(0, "log(1+sinh(x))*cos(x)");
  }
}
