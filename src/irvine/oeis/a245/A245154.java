package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245154 E.g.f.: (cosh(3*x) + sinh(3*x)*cosh(x)) / sqrt(1 - sinh(x)^2*sinh(3*x)^2).
 *
 * E.g.f.: (cosh(3*x) + sinh(3*x)*cosh(x)) / sqrt(1 - sinh(x)^2*sinh(3*x)^2)
 * @author Georg Fischer
 */
public class A245154 extends EgfSequence {

  /** Construct the sequence. */
  public A245154() {
    super(0, "(cosh((3*x))+(sinh((3*x))*cosh(x)))/sqrt((1-((sinh(x)^2)*(sinh((3*x))^2))))");
  }
}
