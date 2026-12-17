package irvine.oeis.a250;

import irvine.oeis.gf.EgfSequence;

/**
 * A250915 E.g.f.: (32 - 31*cosh(x)) / (41 - 40*cosh(x)).
 *
 * E.g.f.: (32 - 31*cosh(x)) / (41 - 40*cosh(x)), even powers
 * @author Georg Fischer
 */
public class A250915 extends EgfSequence {

  /** Construct the sequence. */
  public A250915() {
    super(0, 2, "((32)-((31)*cosh(x)))/((41)-((40)*cosh(x)))");
  }
}
