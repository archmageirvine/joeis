package irvine.oeis.a388;

import irvine.math.z.Z;
import irvine.oeis.WordRunCounts;
import irvine.oeis.triangle.Triangle;

/**
 * A388718 Triangle read by rows: T(n,k) is the number of binary strings of length n which are not all zero and whose shortest run of 1's is of length k.
 * @author Gregory Morse
 */
public class A388718 extends Triangle {


  private final WordRunCounts mCounts = new WordRunCounts(2);

  /** Construct the sequence. */
  public A388718() {
    super(1, 1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.shortestAtLeast(n + 1, k + 1).subtract(mCounts.shortestAtLeast(n + 1, k + 2));
  }
}
