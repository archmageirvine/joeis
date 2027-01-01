package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A138033 a(n) = max_{ 1 &lt;= i &lt;= n-1 } min{ wt(i), wt(n-i) }, where wt() = A000120() is the binary weight function; a(1) = 0 by convention.
 * @author Gregory Morse
 */
public class A138033 extends LambdaSequence {

  /** Construct the sequence. */
  public A138033() {
    super(1, n -> {
      int max = 0;
      for (long k = 1; k <= n / 2; ++k) {
        max = Math.max(max, Math.min(Long.bitCount(k), Long.bitCount(n - k)));
      }
      return Z.valueOf(max);
    });
  }
}
