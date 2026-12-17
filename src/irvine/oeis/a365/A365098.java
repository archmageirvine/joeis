package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A365098 Primes p such that Sum_{k=1..p-1} q^2_p(k) == 0 (mod p), with q_p(k) a Fermat quotient.
 * @author Georg Fischer
 */
public class A365098 extends FilterSequence {

  /** Construct the sequence. */
  public A365098() {
    super(1, new A000040(), p -> {
      final Z m = p.square();
      Z sum = Z.ZERO;
      for (Z k = Z.TWO; k.compareTo(p) < 0; k = k.add(1)) {
        sum = sum.add(k.modPow(p.subtract(1), m).subtract(1).divide(p).square());
      }
      return sum.mod(p).isZero();
    });
  }
}
