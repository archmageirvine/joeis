package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009364 Expansion of e.g.f. log(1 + tan(sin(x))).
 * @author Sean A. Irvine
 */
public class A009364 extends EgfSequence {

  /** Construct the sequence. */
  public A009364() {
    super(0, "log(1+tan(sin(x)))");
  }
}
