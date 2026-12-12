package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.triangle.Triangle;

/**
 * A105147 Triangular array read by rows: T(n,k) = number of compositions of n having smallest part equal to k.
 * @author Gregory Morse
 */
public class A105147 extends Triangle {

  private final CompositionPartExtremes mCounts = new CompositionPartExtremes();

  /** Construct the sequence. */
  public A105147() {
    setOffset(1);
    hasRAM(true);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.minimum(n + 1, k + 1);
  }
}
