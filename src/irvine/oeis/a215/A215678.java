package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215678 n-th derivative of sec(x)^sinh(x) at x=0.
 *
 * E.g.f.: sec(x)^sinh(x)
 * @author Georg Fischer
 */
public class A215678 extends EgfSequence {

  /** Construct the sequence. */
  public A215678() {
    super(0, "exp((log(sec(x))*sinh(x)))");
  }
}
