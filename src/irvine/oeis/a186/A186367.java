package irvine.oeis.a186;

import irvine.oeis.gf.EgfSequence;

/**
 * A186367 Number of cycles in all cycle-up-down permutations of {1,2,...,n}. A permutation is said to be cycle-up-down if it is a product of up-down cycles. A cycle (b(1), b(2), ...) is said to be up-down if, when written with its smallest element in the first position, it satisfies b(1)&lt;b(2)&gt;b(3)&lt;... .
 *
 * E.g.f.: -log(1-sin(x)) / (1-sin(x))
 * @author Georg Fischer
 */
public class A186367 extends EgfSequence {

  /** Construct the sequence. */
  public A186367() {
    super(1, "-(log((1-sin(x)))/(1-sin(x)))");
  }
}
