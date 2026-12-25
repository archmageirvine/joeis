package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.recur.MultisetMaxima;
import irvine.oeis.triangle.Triangle;

/**
 * A334778 Triangle read by rows: T(n,k) is the number of permutations of 2 indistinguishable copies of 1..n arranged in a circle with exactly k local maxima.
 * @author Gregory Morse
 */
public class A334778 extends Triangle {

  private final MultisetMaxima mCounter = new MultisetMaxima(2);

  /** Construct the sequence. */
  public A334778() {
    super(0);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mCounter.circular(n, k);
  }
}
