package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009327 Expansion of e.g.f. log(1+sin(sin(x))).
 * @author Sean A. Irvine
 */
public class A009327 extends EgfSequence {

  /** Construct the sequence. */
  public A009327() {
    super(0, "log(1+sin(sin(x)))");
  }
}
