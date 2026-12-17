package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245502 Number of endofunctions f on [n] such that f^6(i) = f(i) for all i in [n].
 * @author Georg Fischer
 */
public class A245502 extends EgfSequence {

  /** Construct the sequence. */
  public A245502() {
    super(0, "exp(x*exp(x)+x^5*exp(x)^5/5)");
  }
}
