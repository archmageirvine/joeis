package irvine.oeis.a186;

import irvine.oeis.gf.EgfSequence;

/**
 * A186758 Number of permutations of {1,2,...,n} with no increasing cycles of length &gt;=2. A cycle (b(1), b(2), ...) is said to be increasing if, when written with its smallest element in the first position, it satisfies b(1)&lt;b(2)&lt;b(3)&lt;... .
 * @author Georg Fischer
 */
public class A186758 extends EgfSequence {

  /** Construct the sequence. */
  public A186758() {
    super(0, "exp(1+x-exp(x))/(1-x)");
  }
}
