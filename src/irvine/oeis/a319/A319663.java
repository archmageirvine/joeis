package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319663 Irregular triangle read by rows: T(n,k) = 5^k mod 2^n, n &gt;= 2, 0 &lt;= k &lt;= 2^(n-2) - 1.
 * @author Gregory Morse
 */
public class A319663 extends LambdaSequence {

  /** Construct the sequence. */
  public A319663() {
    super(2, n -> {
      final long start = Long.highestOneBit(n - 1);
      return Z.FIVE.modPow(n - 1 - start, Z.valueOf(start).shiftLeft(2));
    });
  }
}
