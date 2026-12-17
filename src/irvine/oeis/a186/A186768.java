package irvine.oeis.a186;

import irvine.oeis.gf.EgfSequence;

/**
 * A186768 Number of nonincreasing odd cycles in all permutations of {1,2,...,n}. A cycle (b(1), b(2), ...) is said to be increasing if, when written with its smallest element in the first position, it satisfies b(1)&lt;b(2)&lt;b(3)&lt;... .  A cycle is said to be odd if it has an odd number of entries.
 *
 * E.g.f.: (log((1+x)/(1-x))-2*sinh(x))/(2*(1-x))
 * @author Georg Fischer
 */
public class A186768 extends EgfSequence {

  /** Construct the sequence. */
  public A186768() {
    super(0, "(log(((1+x)/(1-x)))-(2*sinh(x)))/(2*(1-x))");
  }
}
