package irvine.oeis.a205;

import irvine.oeis.gf.EgfSequence;

/**
 * A205580 E.g.f.: 1/(cos(x) - sin(x)*cosh(x)).
 *
 * E.g.f.: 1/(cos(x) - sin(x)*cosh(x))
 * @author Georg Fischer
 */
public class A205580 extends EgfSequence {

  /** Construct the sequence. */
  public A205580() {
    super(0, "1/(cos(x)-(sin(x)*cosh(x)))");
  }
}
