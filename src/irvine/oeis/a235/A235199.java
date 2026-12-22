package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A235199 Self-inverse and multiplicative permutation of integers: For n &lt; 4, a(n)=n, a(5)=7 and a(7)=5, a(p_i) = p_{a(i)} for primes with index i &gt; 4, and a(u * v) = a(u) * a(v) for u, v &gt; 0.
 * @author Gregory Morse
 */
public class A235199 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A235199() {
    super(0, (self, p, e) -> {
      if (p.equals(Z.valueOf(5))) {
        return Z.valueOf(7).pow(e);
      }
      if (p.equals(Z.valueOf(7))) {
        return Z.valueOf(5).pow(e);
      }
      if (p.compareTo(Z.FIVE) < 0) {
        return p.pow(e);
      }
      final Z index = Functions.PRIME_PI.z(p);
      return Functions.PRIME.z(self.a(index)).pow(e);
    });
  }

  @Override
  public Z a(final Z n) {
    return n.isZero() ? Z.ZERO : super.a(n);
  }
}
