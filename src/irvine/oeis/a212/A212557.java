package irvine.oeis.a212;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A212557 Primes p such that (p, p-9) is an irregular pair.
 * @author Georg Fischer
 */
public class A212557 extends FilterSequence {

  private static boolean is(final Z p) {
    if (p.compareTo(9) <= 0) {
      return false;
    }
    // Faulhaber's formula: sum j^(p-9) = p*B_(p-9) (mod p^2).
    final Z mod = p.square();
    final Z k = p.subtract(9);
    Z sum = Z.ZERO;
    for (Z j = Z.ONE; j.compareTo(p) < 0; j = j.add(1)) {
      sum = sum.add(j.modPow(k, mod));
    }
    return sum.mod(mod).isZero();
  }

  /** Construct the sequence. */
  public A212557() {
    super(1, new A000040(), A212557::is);
  }
}
