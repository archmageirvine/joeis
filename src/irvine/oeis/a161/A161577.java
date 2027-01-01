package irvine.oeis.a161;

/**
 * A161577 a(1)=2. a(n) = the smallest integer &gt; a(n-1) such that d(a(n)) &gt;= d(n), where d(n) = the number of divisors of n.
 * @author Gregory Morse
 */
public class A161577 extends A161576 {

  /** Construct the sequence. */
  public A161577() {
    super(2, 0);
  }
}
