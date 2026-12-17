package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A130076 Primes p such that p^2 divides 5^p - 3^p - 2^p.
 * @author Georg Fischer
 */
public class A130076 extends FilterSequence {

  /** Construct the sequence. */
  public A130076() {
    super(1, new A000040(), p -> {
      final Z m = p.square();
      return Z.FIVE.modPow(p, m).subtract(Z.THREE.modPow(p, m)).subtract(Z.TWO.modPow(p, m)).mod(m).isZero();
    });
  }
}
