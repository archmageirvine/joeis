package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009342 Expansion of e.g.f.: log(1+sin(x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009342 extends EgfSequence {

  /** Construct the sequence. */
  public A009342() {
    super(0, "log(1+(sin(x)/cosh(x)))");
  }
}
