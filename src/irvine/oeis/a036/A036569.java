package irvine.oeis.a036;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;

/**
 * A036569 Increments used in Sedgewick-Incerpi upper bound for shell sort.
 * @author Sean A. Irvine
 */
public class A036569 extends CachedSequence {

  private final DirectSequence mB = DirectSequence.create(new A036567());

  /** Construct the sequence. */
  public A036569() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    final int k = (int) ((1 + Math.sqrt(8L * n - 7)) / 2);
    return a(n - k).multiply(mB.a(k));
  }
}
