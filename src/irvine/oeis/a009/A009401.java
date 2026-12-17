package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009401 Expansion of e.g.f. log(1+tanh(x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009401 extends EgfSequence {

  /** Construct the sequence. */
  public A009401() {
    super(0, "log(1+(tanh(x)/cosh(x)))");
  }
}
