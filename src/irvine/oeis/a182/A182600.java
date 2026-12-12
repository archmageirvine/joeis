package irvine.oeis.a182;

import irvine.oeis.a001.A001605;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A182600 Run length of the n-th run of Fibonacci composites.
 * @author Gregory Morse
 */
public class A182600 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A182600() {
    super(1, (n, s) -> s[0].a(n + 3).subtract(s[0].a(n + 2)).subtract(1),
      source(1, new A001605()));
  }
}
