package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.WordRunCounts;
import irvine.oeis.triangle.Triangle;

/**
 * A229756 Triangle T(n,k): the number of binary sequences of n zeros and n ones in which the longest run is of length k.
 * @author Gregory Morse
 */
public class A229756 extends Triangle {


  /** Construct the sequence. */
  public A229756() {
    super(1, 1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return WordRunCounts.balanced(n + 1, k + 1, false).subtract(WordRunCounts.balanced(n + 1, k, false));
  }
}
