package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.triangle.ModifiedPascalTriangle;

/**
 * A383753 Triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= n, read by rows, where T(n,k) = 2^(n-k) * T(n-1,k-1) + 3^k * T(n-1,k) with T(n,k) = n^k if n*k=0.
 * @author Gregory Morse
 */
public class A383753 extends ModifiedPascalTriangle {

  private final Z mBase;

  protected A383753(final int base) {
    super(0);
    mBase = Z.valueOf(base);
  }

  /** Construct the sequence. */
  public A383753() {
    this(2);
  }

  @Override
  protected Z factorF(final long n, final long k) {
    return mBase.pow(n - k);
  }

  @Override
  protected Z factorG(final long n, final long k) {
    return mBase.add(1).pow(k);
  }
}
