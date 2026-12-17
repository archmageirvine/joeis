package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013564 Expansion of e.g.f. arcsinh(log(x+1)/exp(x)).
 * @author Sean A. Irvine
 */
public class A013564 extends EgfSequence {

  /** Construct the sequence. */
  public A013564() {
    super(1, "asinh((log(1+x)/exp(x)))");
  }
}
