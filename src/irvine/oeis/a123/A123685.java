package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A123685 Counts compositions as described by table A047969; however, only those ending with an odd part are considered.
 * @author Gregory Morse
 */
public class A123685 extends BaseTriangle {

  /** Construct the sequence. */
  public A123685() {
    super(1, 1, 1);
  }

  // Tuples of length n+1-m with maximum m and prescribed final parity.
  static Z count(final int n, final int m, final boolean odd) {
    final int r = odd ? 1 : 0;
    return Z.valueOf(m).pow(n - m).multiply((m + r) / 2)
      .subtract(Z.valueOf(m - 1).pow(n - m).multiply((m - 1 + r) / 2));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return count(n, k, true);
  }
}
