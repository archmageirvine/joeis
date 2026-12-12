package irvine.oeis.a202;

import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A202172 Squares containing only the digits 0, 4 or 8.
 * @author Gregory Morse
 */
public class A202172 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A202172() {
    super(1, (n, s) -> s[0].a(n).square(),
      source(1, new A202170()));
  }
}
