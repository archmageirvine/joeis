package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009182 Expansion of cosh(x)/cos(tan(x)).
 * @author Sean A. Irvine
 */
public class A009182 extends EgfSequence {

  /** Construct the sequence. */
  public A009182() {
    super(0, 2, "cosh(x)/cos(tan(x))");
  }
}
