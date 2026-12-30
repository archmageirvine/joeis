package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A139054 Array read by rows: row n lists the first 4 primes with n digits.
 * @author Gregory Morse
 */
public class A139054 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A139054() {
    super(1, 1, 1, 1, n -> 4, (n, k) -> {
      Z p = Z.TEN.pow(n - 1);
      for (int j = 0; j < k; ++j) {
        p = Functions.NEXT_PRIME.z(p);
      }
      return p;
    });
  }
}
