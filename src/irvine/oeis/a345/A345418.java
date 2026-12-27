package irvine.oeis.a345;

/**
 * A345418 Table read by upward antidiagonals: Given m, n &gt;= 1, write gcd(prime(m),prime(n)) as d = u*prime(m)+v*prime(n) where u, v are minimal; T(m,n) = v.
 * @author Gregory Morse
 */
public class A345418 extends A345415 {

  /** Construct the sequence. */
  public A345418() {
    super(true, 2);
  }
}
