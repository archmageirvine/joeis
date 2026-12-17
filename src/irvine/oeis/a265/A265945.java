package irvine.oeis.a265;

import irvine.oeis.gf.EgfSequence;

/**
 * A265945 n-th derivative of x^(2*x) at x=1.
 *
 * E.g.f.: (x+1)^(2*x+2)
 * @author Georg Fischer
 */
public class A265945 extends EgfSequence {

  /** Construct the sequence. */
  public A265945() {
    super(0, "exp((log((x+1))*((2*x)+2)))");
  }
}
