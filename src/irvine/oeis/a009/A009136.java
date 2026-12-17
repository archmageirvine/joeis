package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009136 Expansion of e.g.f. cosh(x*log(1+x)).
 * @author Sean A. Irvine
 */
public class A009136 extends EgfSequence {

  /** Construct the sequence. */
  public A009136() {
    super(0, "cosh((x*log(1+x)))");
  }
}
