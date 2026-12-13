package irvine.oeis.a247;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A247105 Variation of Flavius Josephus's sieve: Start with the natural numbers; at the k-th sieving step, make k passes removing every k-th term of the sequence remaining after the previous sieving step; iterate.
 * @author Gregory Morse
 */
public class A247105 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    // Invert the sieve on zero-based ranks.
    Z rank = Z.valueOf(mN++);
    for (int k = mN; k >= 2; --k) {
      for (int j = 0; j < k; ++j) {
        rank = rank.add(rank.divide(k - 1L));
      }
    }
    return rank.add(1);
  }
}
