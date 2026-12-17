package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009159 Expansion of cosh(tan(x))*cos(x).
 * @author Sean A. Irvine
 */
public class A009159 extends EgfSequence {

  /** Construct the sequence. */
  public A009159() {
    super(0, 2, "cosh(tan(x))*cos(x)");
  }
}
