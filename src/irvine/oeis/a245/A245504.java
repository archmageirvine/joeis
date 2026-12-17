package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245504 Number of endofunctions f on [n] such that f^8(i) = f(i) for all i in [n].
 * @author Georg Fischer
 */
public class A245504 extends EgfSequence {

  /** Construct the sequence. */
  public A245504() {
    super(0, "exp(x*exp(x)+x^7*exp(x)^7/7)");
  }
}
