package irvine.oeis.a157;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A157438 Primes p such that p^2 divides A085606((p-1)/2) = ((p-1)/2-1)^((p-1)/2) - 1.
 * @author Georg Fischer
 */
public class A157438 extends FilterSequence {

  /** Construct the sequence. */
  public A157438() {
    super(1, new A000040(), p -> {
      final Z n = p.subtract(1).divide2();
      return p.isOdd() && n.subtract(1).modPow(n, p.square()).isOne();
    });
  }
}
