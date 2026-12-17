package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009253 Expansion of exp(tan(x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009253 extends EgfSequence {

  /** Construct the sequence. */
  public A009253() {
    super(0, "exp((tan(x)/cos(x)))");
  }
}
