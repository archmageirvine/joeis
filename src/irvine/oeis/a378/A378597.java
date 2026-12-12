package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A378597 M\u00f6bius transform of A378450, where A378450 is the number of positive numbers k &lt;= sigma(n) that are not a sum of any subset of distinct divisors of n.
 * @author Gregory Morse
 */
public class A378597 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A378597() {
    super(1, (n, s) -> Z.valueOf(n).subtract(s[0].a(n)),
      source(1, new A378596()));
  }
}
