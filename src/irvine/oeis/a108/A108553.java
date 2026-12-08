package irvine.oeis.a108;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A108553 Square array, read by antidiagonals, where row n equals the crystal ball sequence for D_n lattice.
 * @author Gregory Morse
 */
public class A108553 extends LambdaArray {

  /** Construct the sequence. */
  public A108553() {
    super(0, 0, 0, 1, (n, k) -> Integers.SINGLETON.sum(0, Math.min(n, k),
        j -> Binomial.binomial(n + k - j, k - j).multiply(numerator(n, j))));
  }

  static Z numerator(final long n, final long j) {
    final Z a = Binomial.binomial(2 * n, 2 * j);
    return n < 2 ? a : a.subtract(Binomial.binomial(n - 2, j - 1).multiply(2 * n));
  }
}
