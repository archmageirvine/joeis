package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009168 Expansion of cosh(tan(x)^2).
 * @author Sean A. Irvine
 */
public class A009168 extends EgfSequence {

  /** Construct the sequence. */
  public A009168() {
    super(0, 2, "cosh((tan(x)^2))");
  }
}
