package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A261137 Number of set partitions B'_t(n) of {1,2,...,t} into at most n parts, so that no part contains both 1 and t, or both i and i+1 with 1 &lt;= i &lt; t; triangle B'_t(n), t&gt;=0, 0&lt;=n&lt;=t, read by rows.
 * @author Gregory Morse
 */
public class A261137 extends Triangle {

  /** Construct the sequence. */
  public A261137() {
    super(0);
  }

  private final A261139 mExact = new A261139();
  private int mLoaded = -1;

  @Override
  protected Z compute(final int n, final int k) {
    while (mLoaded < n) {
      ++mLoaded;
      for (int j = 0; j <= mLoaded; ++j) {
        mExact.next();
      }
    }
    final Z term = mExact.get(n, k);
    return k == 0 ? term : get(n, k - 1).add(term);
  }
}
