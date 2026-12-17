package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009125 Expansion of e.g.f. cosh(log(1+tan(x))).
 * @author Sean A. Irvine
 */
public class A009125 extends EgfSequence {

  /** Construct the sequence. */
  public A009125() {
    super(0, "cosh(log(1+tan(x)))");
  }
}
