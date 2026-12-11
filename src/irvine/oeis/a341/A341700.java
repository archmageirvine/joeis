package irvine.oeis.a341;

import irvine.oeis.a034.A034387;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A341700 Sum of the primes p satisfying n &lt; p &lt;= 2n.
 * @author Gregory Morse
 */
public class A341700 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A341700() {
    super(1, (n, s) -> s[0].a(2 * n).subtract(s[0].a(n)),
      source(1, new A034387()));
  }
}
