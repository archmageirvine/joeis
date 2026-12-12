package irvine.oeis.a101;

import irvine.oeis.a099.A099802;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A101909 Number of primes between 2n and 4n.
 * @author Gregory Morse
 */
public class A101909 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A101909() {
    super(1, (n, s) -> s[0].a(2 * n).subtract(s[0].a(n)),
      source(1, new A099802()));
  }
}
