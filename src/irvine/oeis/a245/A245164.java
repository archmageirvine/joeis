package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245164 E.g.f.: (cosh(2*x) + sinh(2*x)*cosh(3*x)) / sqrt(1 - sinh(2*x)^2*sinh(3*x)^2).
 *
 * E.g.f.: (cosh(2*x) + sinh(2*x)*cosh(3*x)) / sqrt(1 - sinh(2*x)^2*sinh(3*x)^2)
 * @author Georg Fischer
 */
public class A245164 extends EgfSequence {

  /** Construct the sequence. */
  public A245164() {
    super(0, "(cosh((2*x))+(sinh((2*x))*cosh((3*x))))/sqrt((1-((sinh((2*x))^2)*(sinh((3*x))^2))))");
  }
}
