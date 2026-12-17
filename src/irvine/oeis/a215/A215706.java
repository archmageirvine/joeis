package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215706 n-th derivative of (((x^x)^x)^x)^x at x=1.
 *
 * E.g.f.: (x+1)^((x+1)^4)
 * @author Georg Fischer
 */
public class A215706 extends EgfSequence {

  /** Construct the sequence. */
  public A215706() {
    super(0, "exp((log((x+1))*((x+1)^4)))");
  }
}
