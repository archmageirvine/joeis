package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A337331 Number of pairs of divisors of n, (d1,d2), with d1 &lt;= d2, whose average is an integer and divides n.
 * @author Gregory Morse
 */
public class A337331 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A337331() {
    super(1, 1, false, (n, x, y) -> x.isEven() == y.isEven() && n.multiply2().mod(x.add(y)).isZero() ? Z.ONE : Z.ZERO);
  }
}
