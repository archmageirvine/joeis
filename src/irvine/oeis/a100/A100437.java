package irvine.oeis.a100;

/**
 * A100437 Number of distinct products i*j*k*l for 1 &lt;= i &lt;= j &lt;= k &lt;= l &lt;= n.
 * @author Gregory Morse
 */
public class A100437 extends A100435 {

  @Override
  protected void update(final long n) {
    for (long k = 1; k <= n; ++k) {
      for (long j = 1; j <= k; ++j) {
        for (long i = 1; i <= j; ++i) {
          add(i * j * k * n);
        }
      }
    }
  }
}
