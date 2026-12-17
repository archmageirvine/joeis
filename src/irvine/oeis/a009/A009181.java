package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009181 Expansion of cosh(x)/cos(sin(x)).
 * @author Sean A. Irvine
 */
public class A009181 extends EgfSequence {

  /** Construct the sequence. */
  public A009181() {
    super(0, 2, "cosh(x)/cos(sin(x))");
  }
}
