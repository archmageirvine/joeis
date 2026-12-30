package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A235200 Self-inverse and multiplicative permutation of integers: a(0)=0, a(1)=1, a(2)=2, a(3)=5 and a(5)=3, a(p_i) = p_{a(i-1)+1} for primes with index i &gt; 3, and a(u * v) = a(u) * a(v) for u, v &gt; 0.
 * @author Gregory Morse
 */
public class A235200 extends MultiplicativeSequence {

  // Exchange blocks of equal prime factors before transforming the other
  // primes recursively by index. Any incomplete block stays unchanged.
  protected A235200(final Z x, final int r, final Z y, final int s, final int shift) {
    super(0, (self, p, e) -> {
      if (p.equals(x)) {
        return y.pow(s * (e / r)).multiply(x.pow(e % r));
      }
      if (p.equals(y)) {
        return x.pow(r * (e / s)).multiply(y.pow(e % s));
      }
      final Z index = Functions.PRIME_PI.z(p).subtract(shift);
      return Functions.PRIME.z(self.a(index).add(shift)).pow(e);
    });
  }

  /** Construct the sequence. */
  public A235200() {
    this(Z.THREE, 1, Z.FIVE, 1, 1);
  }

  @Override
  public Z a(final Z n) {
    return n.isZero() ? Z.ZERO : super.a(n);
  }
}
