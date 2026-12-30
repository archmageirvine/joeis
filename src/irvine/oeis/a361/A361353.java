package irvine.oeis.a361;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.a359.A359985;

/**
 * A361353 Triangle read by rows: T(n,k) is the number of simple quasi series-parallel matroids on [n] with rank k, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A361353 extends A359985 {

  /** Construct the sequence. */
  public A361353() {
    super(1);
  }

  @Override
  protected Polynomial<Z> component(final int n) {
    return mSimple.get(n);
  }
}
