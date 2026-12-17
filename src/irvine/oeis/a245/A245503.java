package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245503 Number of endofunctions f on [n] such that f^7(i) = f(i) for all i in [n].
 * @author Georg Fischer
 */
public class A245503 extends EgfSequence {

  /** Construct the sequence. */
  public A245503() {
    super(0, "exp(x*exp(x)+x^2*exp(x)^2/2+x^3*exp(x)^3/3+x^6*exp(x)^6/6)");
  }
}
