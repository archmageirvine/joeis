package irvine.oeis.a186;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a052.A052186;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A186373 Triangle read by rows: T(n,k) is the number of permutations of [n] having k strong fixed blocks (see first comment for definition).
 * @author Gregory Morse
 */
public class A186373 extends BaseTriangle {

  private final DirectSequence mNone = DirectSequence.forceCreate(0, new A052186());

  /** Construct the sequence. */
  public A186373() {
    super(0, 0, 0, n -> 1 + (n + 2) / 3);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k == 0) {
      return mNone.a(n);
    }
    // A strong block is a maximal run of singleton direct-sum components.
    // Extend its first run, or remove a run of length one and its prefix.
    Z sum = n > 3 * k - 2 ? get(n - 1, k) : Z.ZERO;
    for (int j = k == 1 ? 0 : 2; j <= n - 1 - Math.max(0, 3 * k - 5); ++j) {
      sum = sum.add(mNone.a(j).multiply(get(n - 1 - j, k - 1)));
    }
    return sum;
  }
}
