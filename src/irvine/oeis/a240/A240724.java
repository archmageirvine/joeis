package irvine.oeis.a240;

import irvine.oeis.a062.A062391;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A240724 Primes arising in A062391.
 * @author Gregory Morse
 */
public class A240724 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A240724() {
    super(1, (n, s) -> s[0].a(n).add(s[0].a(n + 1)).add(s[0].a(n + 2)),
      source(1, new A062391()));
  }
}
