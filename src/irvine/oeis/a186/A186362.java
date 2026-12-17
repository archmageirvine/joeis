package irvine.oeis.a186;

import irvine.oeis.gf.EgfSequence;

/**
 * A186362 Number of non-up-down cycles in all permutations of {1,2,...,n}. A cycle (b(1), b(2), ...) is said to be up-down if, when written with its smallest element in the first position, it satisfies b(1)&lt;b(2)&gt;b(3)&lt;... .
 *
 * E.g.f.: log( (1-sin(x))/(1-x) ) / (1-x)
 * @author Georg Fischer
 */
public class A186362 extends EgfSequence {

  /** Construct the sequence. */
  public A186362() {
    super(0, "log(((1-sin(x))/(1-x)))/(1-x)");
  }
}
