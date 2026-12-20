package irvine.oeis.a022;

import irvine.oeis.a000.A000040;

/**
 * A022835 a(n) = c(1)p(3) + ... + c(n)p(n+2), where c(i) = 1 if a(i-1) &lt; p(i+2) and c(i) = -1 if a(i-1) &gt;= p(i+2) (p(i) = primes).
 * @author Sean A. Irvine
 */
public class A022835 extends A022831 {

  /** Construct the sequence. */
  public A022835() {
    super(0, new A000040().skip(2), false);
  }
}
