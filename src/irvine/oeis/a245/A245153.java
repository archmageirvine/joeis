package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245153 E.g.f.: (cosh(x) + sinh(x)*cosh(3*x)) / sqrt(1 - sinh(x)^2*sinh(3*x)^2).
 *
 * E.g.f.: (cosh(x) + sinh(x)*cosh(3*x)) / sqrt(1 - sinh(x)^2*sinh(3*x)^2)
 * @author Georg Fischer
 */
public class A245153 extends EgfSequence {

  /** Construct the sequence. */
  public A245153() {
    super(0, "(cosh(x)+(sinh(x)*cosh((3*x))))/sqrt((1-((sinh(x)^2)*(sinh((3*x))^2))))");
  }
}
