package irvine.oeis.a364;

/**
 * A364280 Lexicographically earliest sequence of distinct positive integers such that a(n) is the least novel multiple of m, the product of all primes q &lt; gpf(a(n-2)*a(n-1)) which do not divide a(n-2)*a(n-1); a(1) = 1, a(2) = 2.
 * @author Gregory Morse
 */
public class A364280 extends A364154 {

  /** Construct the sequence. */
  public A364280() {
    super(true, false);
  }
}
