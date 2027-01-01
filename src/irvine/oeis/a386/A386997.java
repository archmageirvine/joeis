package irvine.oeis.a386;

import irvine.math.z.Z;
import irvine.oeis.a003.A003056;
import irvine.oeis.a385.A385001;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A386997 Irregular triangle read by rows: T(n,k) is the sum of all parts of all partitions of n with k designated summands, n &gt;= 1, 1 &lt;= k &lt;= A003056(n).
 * @author Gregory Morse
 */
public class A386997 extends BaseTriangle {

  private static final A003056 WIDTH = new A003056();
  private final A385001 mTriangle = new A385001();

  /** Construct the sequence. */
  public A386997() {
    super(1, 1, 1, r -> WIDTH.a(r + 1).intValueExact());
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mTriangle.triangleElement(n, k).multiply(n);
  }
}
