package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.a186.A186445;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A213424 Number of partitions of n in which all parts are &gt;= 2 and the largest part occurs at least five times.
 * @author Gregory Morse
 */
public class A213424 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A213424() {
    super(10, (n, s) -> s[0].a(n).subtract(Z.valueOf(2).multiply(s[0].a(n - 1))).add(s[0].a(n - 2)),
      source(0, new A186445()));
  }
}
