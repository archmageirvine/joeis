package irvine.oeis.a205;
// manually unsigned at 2021-11-01 18:36

import irvine.oeis.gf.EgfSequence;

/**
 * A205182 E.g.f.: (cosh(x) + sin(x)) / (cos(x) - sinh(x)).
 * @author Georg Fischer
 */
public class A205182 extends EgfSequence {

  /** Construct the sequence. */
  public A205182() {
    super(0, "(cosh(x)+sin(x))/(cos(x)-sinh(x))");
  }
}
