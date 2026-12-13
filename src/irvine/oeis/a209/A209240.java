package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.WordRunCounts;
import irvine.oeis.triangle.Triangle;

/**
 * A209240
 * @author Gregory Morse
 */
public class A209240 extends Triangle {


  private final WordRunCounts mCounts = new WordRunCounts(3);

  /** Construct the sequence. */
  public A209240() {
    super(0, 1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.longestAtMost(n, k).subtract(mCounts.longestAtMost(n, k - 1));
  }
}
