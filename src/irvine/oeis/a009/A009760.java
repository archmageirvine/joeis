package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009760 Expansion of e.g.f. tan(x)/cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009760 extends EgfSequence {

  /** Construct the sequence. */
  public A009760() {
    super(0, "tan(x)/cosh(log(1+x))");
  }
}
