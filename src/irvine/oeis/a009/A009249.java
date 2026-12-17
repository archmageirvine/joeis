package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009249 E.g.f. exp(tan(x)*log(1+x)).
 * @author Sean A. Irvine
 */
public class A009249 extends EgfSequence {

  /** Construct the sequence. */
  public A009249() {
    super(0, "exp((tan(x)*log(1+x)))");
  }
}
