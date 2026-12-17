package irvine.oeis.a176;

import irvine.oeis.gf.EgfSequence;

/**
 * A176118 The n-th derivative of 1/x^x, evaluated at x=1.
 *
 * E.g.f.: 1/(x+1)^(x+1)
 * @author Georg Fischer
 */
public class A176118 extends EgfSequence {

  /** Construct the sequence. */
  public A176118() {
    super(0, "1/exp((log((x+1))*(x+1)))");
  }
}
