package irvine.oeis.a249;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A249421 A(n,k) = exponent of the largest power of n-th prime which divides the product of the elements on row (k-1) of Pascal's triangle; a square array read by antidiagonals.
 * @author Gregory Morse
 */
public class A249421 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A249421() {
    super(1, (n, k) -> {
      final long p = Functions.PRIME.l(n);
      long sum = 0;
      // Sum the carries across the row for each prime power.
      for (long q = p; q < k; q *= p) {
        final long t = (k - 1) / q;
        sum += t * (q * (t + 1) - k);
      }
      return Z.valueOf(sum);
    });
  }
}
