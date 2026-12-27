package irvine.oeis.a345;

/**
 * A345417 Table read by upward antidiagonals: Given m, n &gt;= 1, write gcd(prime(m),prime(n)) as d = u*prime(m)+v*prime(n) where u, v are minimal; T(m,n) = u.
 * @author Gregory Morse
 */
public class A345417 extends A345415 {

  /** Construct the sequence. */
  public A345417() {
    super(true, 1);
  }
}
