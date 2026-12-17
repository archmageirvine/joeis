package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009305 Expansion of e.g.f. log(1 + x*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009305 extends EgfSequence {

  /** Construct the sequence. */
  public A009305() {
    super(0, "log(1+(x*cosh(x)))");
  }
}
