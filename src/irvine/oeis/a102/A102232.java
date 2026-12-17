package irvine.oeis.a102;

import irvine.oeis.gf.EgfSequence;

/**
 * A102232 Number of preferential arrangements of n labeled elements when at least k=three ranks are required.
 *
 * E.g.f.: -(exp(x)^3-3*exp(x)^2+3*exp(x)-1)/(-2+exp(x))
 * @author Georg Fischer
 */
public class A102232 extends EgfSequence {

  /** Construct the sequence. */
  public A102232() {
    super(0, "-(((((exp(x)^3)-(3*(exp(x)^2)))+(3*exp(x)))-1)/((-2)+exp(x)))");
  }
}
