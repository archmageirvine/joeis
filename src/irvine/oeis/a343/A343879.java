package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A343879 Number of pairs (d1, d2) of divisors of n such that d1&lt;d2, d1|n, d2|n, d1|d2 and d1 + d2 &lt;= n.
 * @author Gregory Morse
 */
public class A343879 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A343879() {
    super(1, 1, true, (n, x, y) -> y.compareTo(n) < 0 && y.mod(x).isZero() ? Z.ONE : Z.ZERO);
  }
}
