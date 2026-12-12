package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A378366 Difference between n and the greatest non prime power &lt;= n (allowing 1).
 * @author Gregory Morse
 */
public class A378366 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A378366() {
    super(1, (n, s) -> Z.valueOf(n).subtract(s[0].a(n)),
      source(1, new A378367()));
  }
}
