package irvine.oeis.a007;

import irvine.oeis.gf.EgfSequence;

/**
 * A007550 Natural numbers exponentiated twice.
 * @author Sean A. Irvine
 */
public class A007550 extends EgfSequence {

  /** Construct the sequence. */
  public A007550() {
    super(1, "exp(exp(x*exp(x))-1)");
  }
}
