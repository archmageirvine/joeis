package irvine.oeis.a100;

/**
 * A100436 Number of distinct products i*j*k for 1 &lt;= i &lt; j &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A100436 extends A100435 {

  @Override
  protected void update(final long n) {
    for (long j = 1; j <= n; ++j) {
      for (long i = 1; i < j; ++i) {
        add(i * j * n);
      }
    }
  }
}
