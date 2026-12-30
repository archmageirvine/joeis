package irvine.oeis.a375;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A375219 T(n,k) is the number of permutations of the multiset {1, 1, 1, 2, 2, 2, ..., n, n, n} with k occurrences of fixed triples (j,j,j), where T(n,k), n &gt;= 2, 0 &lt;= k &lt;= n-2 is a triangle read by rows.
 * @author Gregory Morse
 */
public class A375219 extends BaseTriangle {

  private final int mSize;

  protected A375219(final int size) {
    super(2, 2, 0);
    mSize = size;
  }

  /** Construct the sequence. */
  public A375219() {
    this(3);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return Binomial.binomial(n, k).multiply(A375694.count(n - k, mSize));
  }
}
