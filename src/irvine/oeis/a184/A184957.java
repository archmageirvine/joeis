package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.triangle.Triangle;

/**
 * A184957 Triangle read by rows: T(n,k) (n &gt;= 1, 1 &lt;= k &lt;= n) is the number of compositions of n into k parts the first of which is &gt;= all the other parts.
 * @author Gregory Morse
 */
public class A184957 extends Triangle {

  private final CompositionPartExtremes mCounts = new CompositionPartExtremes();

  /** Construct the sequence. */
  public A184957() {
    setOffset(1);
    hasRAM(true);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.firstLargest(n + 1, k + 1);
  }
}
