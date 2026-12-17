package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215680 n-th derivative of sec(x)^tan(x) at x=0.
 *
 * E.g.f.: sec(x)^tan(x)
 * @author Georg Fischer
 */
public class A215680 extends EgfSequence {

  /** Construct the sequence. */
  public A215680() {
    super(0, "exp((log(sec(x))*tan(x)))");
  }
}
