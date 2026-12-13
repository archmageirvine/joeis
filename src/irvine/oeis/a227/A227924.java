package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.WordRunCounts;
import irvine.oeis.triangle.Triangle;

/**
 * A227924 Triangle T(n,k): the number of binary sequences of n zeros and n ones in which the shortest run is of length k.
 * @author Gregory Morse
 */
public class A227924 extends Triangle {


  /** Construct the sequence. */
  public A227924() {
    super(1, 1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return WordRunCounts.balanced(n + 1, k + 1, true).subtract(WordRunCounts.balanced(n + 1, k + 2, true));
  }
}
