package irvine.oeis.a180;

import irvine.oeis.a063.A063990;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A180163 Products of pairs of amicable numbers (see A063990).
 * @author Gregory Morse
 */
public class A180163 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A180163() {
    super(1, (n, s) -> s[0].a(2 * n - 1).multiply(s[0].a(2 * n)),
      source(1, new A063990()));
  }
}
