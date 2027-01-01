package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a006.A006218;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A245095 Triangle read by rows: T(n,k) = A006218(k)*A002865(n-k).
 * @author Gregory Morse
 */
public class A245095 extends BaseTriangle {

  private final A006218 mSums = new A006218();

  /** Construct the sequence. */
  public A245095() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return n == k ? mSums.a(k) : mSums.a(k).multiply(Functions.PARTITIONS.z(n - k).subtract(Functions.PARTITIONS.z(n - k - 1)));
  }
}
