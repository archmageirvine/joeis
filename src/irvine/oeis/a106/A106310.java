package irvine.oeis.a106;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A106310 Primes p such that p^2 divides tribonacci number A000073(k) for some k &gt; 1, yet p does not divide A000073(j) for any 1 &lt; j &lt; k.
 * @author Georg Fischer
 */
public class A106310 extends FilterSequence {

  private static boolean is(final Z p) {
    final Z modulus = p.square();
    Z a = Z.ZERO;
    Z b = Z.ZERO;
    Z c = Z.ONE;
    while (!c.mod(p).isZero()) {
      final Z t = a.add(b).add(c).mod(modulus);
      a = b;
      b = c;
      c = t;
    }
    return c.isZero();
  }

  /** Construct the sequence. */
  public A106310() {
    super(1, new A000040(), A106310::is);
  }
}
