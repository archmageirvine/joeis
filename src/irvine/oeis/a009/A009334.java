package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009334 E.g.f. log(1+sin(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009334 extends EgfSequence {

  /** Construct the sequence. */
  public A009334() {
    super(0, "log1p(sin(x))*exp(x)");
  }
}
