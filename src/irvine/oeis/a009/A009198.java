package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009198 E.g.f. exp(log(1+x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A009198 extends EgfSequence {

  /** Construct the sequence. */
  public A009198() {
    super(0, "exp(log(1+x)/exp(x))");
  }
}
