package irvine.oeis.a129;

import irvine.oeis.gf.EgfSequence;

/**
 * A129324 Third column of PE^2.
 *
 * E.g.f.: (x^2/2) * exp(2 * (exp(x) - 1))
 * @author Georg Fischer
 */
public class A129324 extends EgfSequence {

  /** Construct the sequence. */
  public A129324() {
    super(0, "((x^2)/2)*exp((2*(exp(x)-1)))");
  }
}
