package irvine.oeis.a403;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403211 Number of integers k with 1 &lt;= k &lt;= 2*n-1 and k*(k-1) mod n = 0.
 * @author Gregory Morse
 */
public class A403211 extends LambdaSequence {

  /** Construct the sequence. */
  public A403211() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Z.TWO.multiply(n).subtract(1).longValueExact(), k -> Z.valueOf(k)
        .subtract(1).multiply(k).mod(Z.valueOf(n)).equals(Z.ZERO) ? Z.ONE : Z.ZERO));
  }
}
