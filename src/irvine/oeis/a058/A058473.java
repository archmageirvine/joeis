package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.TridigitalSquareSearch;

/**
 * A058473 Numbers k such that k^2 contains only digits {0,1,9}, not ending with zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058473 extends LambdaSequence {

  /**
   * Search without the cached fourth root.
   * @param n index
   * @return the root
   */
  public static Z compute(final long n) {
    return TridigitalSquareSearch.root(1, n);
  }

  /** Construct the sequence. */
  public A058473() {
    // The full 53-digit square search takes over a minute.
    super(1, n -> n == 4 ? new Z("100990098979999970099500001") : compute(n));
  }
}
