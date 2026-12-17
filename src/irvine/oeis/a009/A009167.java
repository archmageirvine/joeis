package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009167 Expansion of cosh(tan(x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009167 extends EgfSequence {

  /** Construct the sequence. */
  public A009167() {
    super(0, 2, "cosh((tan(x)/cos(x)))");
  }
}
