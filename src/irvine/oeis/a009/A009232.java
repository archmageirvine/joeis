package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009232 Expansion of exp(sinh(x)*sin(x)).
 * @author Sean A. Irvine
 */
public class A009232 extends EgfSequence {

  /** Construct the sequence. */
  public A009232() {
    super(0, 2, "exp((sinh(x)*sin(x)))");
  }
}
