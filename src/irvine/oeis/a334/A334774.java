package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.recur.MultisetMaxima;
import irvine.oeis.triangle.Triangle;

/**
 * A334774 Triangle read by rows: T(n,k) is the number of permutations of 2 indistinguishable copies of 1..n with exactly k local maxima.
 * @author Gregory Morse
 */
public class A334774 extends Triangle {

  private final MultisetMaxima mCounter = new MultisetMaxima(2);

  /** Construct the sequence. */
  public A334774() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mCounter.linear(n + 1, k + 1);
  }
}
