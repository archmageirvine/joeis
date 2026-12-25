package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A316437 Take the integer partition with Heinz number n, divide all parts by the GCD of the parts, then take the Heinz number of the resulting partition.
 * @author Gregory Morse
 */
public class A316437 extends HeinzWords {

  /** Construct the sequence. */
  public A316437() {
    super(A316437::normalize);
  }

  private static Z normalize(final int[] p) {
    Z result = Z.ONE;
    if (p.length != 0) {
      final long gcd = Functions.GCD.l(p);
      for (final int part : p) {
        result = result.multiply(Functions.PRIME.z(part / gcd));
      }
    }
    return result;
  }
}
