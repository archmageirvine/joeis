package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319664 Irregular triangle read by rows: T(n,k) = (-3)^k mod 2^n, n &gt;= 2, 0 &lt;= k &lt;= 2^(n-2) - 1.
 * @author Gregory Morse
 */
public class A319664 extends LambdaSequence {

  /** Construct the sequence. */
  public A319664() {
    super(2, n -> {
      final long start = Long.highestOneBit(n - 1);
      return Z.valueOf(-3).modPow(n - 1 - start, Z.valueOf(start).shiftLeft(2));
    });
  }
}
