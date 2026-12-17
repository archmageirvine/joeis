package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009324 Expansion of e.g.f. log(1+log(1+x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A009324 extends EgfSequence {

  /** Construct the sequence. */
  public A009324() {
    super(0, "log(1+(log(1+x)/exp(x)))");
  }
}
