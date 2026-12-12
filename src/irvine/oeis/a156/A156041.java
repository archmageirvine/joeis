package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.triangle.Triangle;

/**
 * A156041 Array A(n,k) (n&gt;=1, k&gt;=1) read by antidiagonals, where A(n,k) is the number of compositions (ordered partitions) of n into exactly k parts, some of which may be zero, with the first part greater than or equal to all the rest.
 * @author Gregory Morse
 */
public class A156041 extends Triangle {

  private final CompositionPartExtremes mCounts = new CompositionPartExtremes();

  /** Construct the sequence. */
  public A156041() {
    setOffset(1);
    hasRAM(true);
  }

  @Override
  protected Z compute(final int n, final int k) {
    // Add 1 to each weak part. Along this antidiagonal the new total is n+2.
    return mCounts.firstLargest(n + 2, k + 1);
  }
}
