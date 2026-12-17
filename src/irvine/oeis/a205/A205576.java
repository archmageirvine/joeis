package irvine.oeis.a205;

import irvine.oeis.gf.EgfSequence;

/**
 * A205576 E.g.f.: 1/(cos(x) - x*cosh(x)).
 *
 * E.g.f.: 1/(cos(x) - x*cosh(x))
 * @author Georg Fischer
 */
public class A205576 extends EgfSequence {

  /** Construct the sequence. */
  public A205576() {
    super(0, "1/(cos(x)-(x*cosh(x)))");
  }
}
