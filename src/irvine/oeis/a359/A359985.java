package irvine.oeis.a359;

import irvine.math.MemoryFunction1;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a140.A140945;

/**
 * A359985 Triangle read by rows: T(n,k) is the number of quasi series-parallel matroids on [n] with rank k, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A359985 extends A140945 {

  // Choose the component containing the first label.
  private final MemoryFunction1<Polynomial<Z>> mRows = new MemoryFunction1<>() {
    @Override
    protected Polynomial<Z> compute(final int n) {
      if (n == 0) {
        return RING.one();
      }
      Polynomial<Z> sum = RING.zero();
      for (int j = 1; j <= n; ++j) {
        sum = RING.add(sum, RING.multiply(RING.multiply(component(j), get(n - j)), Binomial.binomial(n - 1, j - 1)));
      }
      return sum;
    }
  };

  protected A359985(final int start) {
    super(start);
  }

  /** Construct the sequence. */
  public A359985() {
    this(0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mRows.get(n).coeff(k);
  }
}
