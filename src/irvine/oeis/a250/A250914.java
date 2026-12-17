package irvine.oeis.a250;

import irvine.oeis.gf.EgfSequence;

/**
 * A250914 E.g.f.: (18 - 17*cosh(x)) / (25 - 24*cosh(x)).
 *
 * E.g.f.: (18 - 17*cosh(x)) / (25 - 24*cosh(x)), even powers
 * @author Georg Fischer
 */
public class A250914 extends EgfSequence {

  /** Construct the sequence. */
  public A250914() {
    super(0, 2, "((18)-((17)*cosh(x)))/((25)-((24)*cosh(x)))");
  }
}
