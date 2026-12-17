package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245138 E.g.f.: (cosh(x) + sinh(x)*cosh(2*x)) / sqrt(1 - sinh(x)^2*sinh(2*x)^2).
 *
 * E.g.f.: (cosh(x) + sinh(x)*cosh(2*x)) / sqrt(1 - sinh(x)^2*sinh(2*x)^2)
 * @author Georg Fischer
 */
public class A245138 extends EgfSequence {

  /** Construct the sequence. */
  public A245138() {
    super(0, "(cosh(x)+(sinh(x)*cosh((2*x))))/sqrt((1-((sinh(x)^2)*(sinh((2*x))^2))))");
  }
}
