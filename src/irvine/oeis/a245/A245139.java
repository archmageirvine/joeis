package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245139 E.g.f.: (cosh(2*x) + sinh(2*x)*cosh(x)) / sqrt(1 - sinh(x)^2*sinh(2*x)^2).
 *
 * E.g.f.: (cosh(2*x) + sinh(2*x)*cosh(x)) / sqrt(1 - sinh(x)^2*sinh(2*x)^2)
 * @author Georg Fischer
 */
public class A245139 extends EgfSequence {

  /** Construct the sequence. */
  public A245139() {
    super(0, "(cosh((2*x))+(sinh((2*x))*cosh(x)))/sqrt((1-((sinh(x)^2)*(sinh((2*x))^2))))");
  }
}
