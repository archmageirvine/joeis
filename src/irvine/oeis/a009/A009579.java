package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009579 Expansion of e.g.f. sinh(log(1+x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009579 extends EgfSequence {

  /** Construct the sequence. */
  public A009579() {
    super(0, "sinh((log(1+x)*cos(x)))");
  }
}
