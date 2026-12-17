package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215681 n-th derivative of sech(x)^tan(x) at x=0.
 *
 * E.g.f.: sech(x)^tan(x)
 * @author Georg Fischer
 */
public class A215681 extends EgfSequence {

  /** Construct the sequence. */
  public A215681() {
    super(0, "exp((log(sech(x))*tan(x)))");
  }
}
