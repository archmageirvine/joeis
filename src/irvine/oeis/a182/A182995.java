package irvine.oeis.a182;

import irvine.oeis.a138.A138880;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A182995 Sum of parts of the n-th subsection of the head of the last section of the set of partitions of any odd integer &gt;= 2n+1.
 * @author Gregory Morse
 */
public class A182995 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A182995() {
    super(1, (n, s) -> s[0].a(2 * n + 1).subtract(s[0].a(2 * n - 1)),
      source(1, new A138880()));
  }
}
