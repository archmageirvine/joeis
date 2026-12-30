package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A343824 Sum of the elements in all pairs (d1, d2) of divisors of n such that d1&lt;=d2, d1|n, d2|n, and d1 + d2 &lt;= n.
 * @author Gregory Morse
 */
public class A343824 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A343824() {
    super(1, 1, false, (n, x, y) -> x.add(y).compareTo(n) <= 0 ? x.add(y) : Z.ZERO);
  }
}
