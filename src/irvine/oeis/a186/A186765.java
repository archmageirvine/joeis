package irvine.oeis.a186;

import irvine.oeis.gf.EgfSequence;

/**
 * A186765 Number of permutations of {1,2,...,n} having no increasing even cycles. A cycle (b(1), b(2), ...) is said to be increasing if, when written with its smallest element in the first position, it satisfies b(1)&lt;b(2)&lt;b(3)&lt;... .  A cycle is said to be even if it has an even number of entries.
 *
 * E.g.f.: exp(1-cosh(x))/(1-x)
 * @author Georg Fischer
 */
public class A186765 extends EgfSequence {

  /** Construct the sequence. */
  public A186765() {
    super(0, "exp((1-cosh(x)))/(1-x)");
  }
}
