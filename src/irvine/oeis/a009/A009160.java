package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009160 Expansion of cosh(tan(x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009160 extends EgfSequence {

  /** Construct the sequence. */
  public A009160() {
    super(0, 2, "cosh(tan(x))/cos(x)");
  }
}
