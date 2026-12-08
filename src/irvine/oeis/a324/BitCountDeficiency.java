package irvine.oeis.a324;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Bit-count-weighted divisor deficiency.
 * @author Gregory Morse
 */
final class BitCountDeficiency {

  private BitCountDeficiency() { }

  static Z of(final Z n) {
    if (n.bitCount() == 1) {
      // For 2^k all k+1 divisors have population count one.
      return Z.valueOf(n.bitLength() - 2);
    }
    Z total = Z.valueOf(-2L * n.bitCount());
    for (final Z d : Jaguar.factor(n).divisors()) {
      total = total.add(d.bitCount());
    }
    return total;
  }
}
