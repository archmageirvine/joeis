package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009322 Expansion of e.g.f. log(1+log(1+x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009322 extends EgfSequence {

  /** Construct the sequence. */
  public A009322() {
    super(0, "log(1+(log(1+x)/cos(x)))");
  }
}
