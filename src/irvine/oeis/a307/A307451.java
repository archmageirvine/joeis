package irvine.oeis.a307;

import irvine.oeis.a011.A011373;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A307451 Sum of binary weights of two consecutive Fibonacci numbers minus the binary weight of the following Fibonacci number.
 * @author Gregory Morse
 */
public class A307451 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A307451() {
    super(2, (n, s) -> s[0].a(n - 2).add(s[0].a(n - 1)).subtract(s[0].a(n)),
      source(0, new A011373()));
  }
}
