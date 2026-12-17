package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245165 E.g.f.: (cosh(3*x) + sinh(3*x)*cosh(2*x)) / sqrt(1 - sinh(2*x)^2*sinh(3*x)^2).
 *
 * E.g.f.: (cosh(3*x) + sinh(3*x)*cosh(2*x)) / sqrt(1 - sinh(2*x)^2*sinh(3*x)^2)
 * @author Georg Fischer
 */
public class A245165 extends EgfSequence {

  /** Construct the sequence. */
  public A245165() {
    super(0, "(cosh((3*x))+(sinh((3*x))*cosh((2*x))))/sqrt((1-((sinh((2*x))^2)*(sinh((3*x))^2))))");
  }
}
