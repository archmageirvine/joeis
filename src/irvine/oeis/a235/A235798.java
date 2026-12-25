package irvine.oeis.a235;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a015.A015128;
import irvine.oeis.triangle.Triangle;

/**
 * A235798 Triangle read by rows: T(n,k) = number of occurrences of k in all overpartitions of n.
 * @author Gregory Morse
 */
public class A235798 extends Triangle {

  private final DirectSequence mCounts = DirectSequence.create(0, new A015128());

  /** Construct the sequence. */
  public A235798() {
    super(1);
    hasRAM(true);
  }

  @Override
  protected Z compute(final int n, final int k) {
    Z total = Z.ZERO;
    for (int j = k + 1; j <= n + 1; j += 2 * (k + 1)) {
      total = total.add(mCounts.a(n + 1 - j));
    }
    return total.multiply2();
  }
}
