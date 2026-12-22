package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A234840 Self-inverse and multiplicative permutation of integers: a(0) = 0, a(1) = 1, a(2) = 3, a(3) = 2, a(p_i) = p_{a(i+1)-1} for primes with index i &gt; 2, and a(u * v) = a(u) * a(v) for u, v &gt; 0.
 * @author Gregory Morse
 */
public class A234840 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A234840() {
    super(0, (self, p, e) -> {
      if (p.equals(Z.valueOf(2))) {
        return Z.valueOf(3).pow(e);
      }
      if (p.equals(Z.valueOf(3))) {
        return Z.valueOf(2).pow(e);
      }
      final Z index = Functions.PRIME_PI.z(p).add(1);
      return Functions.PRIME.z(self.a(index).subtract(1)).pow(e);
    });
  }

  @Override
  public Z a(final Z n) {
    return n.isZero() ? Z.ZERO : super.a(n);
  }
}
