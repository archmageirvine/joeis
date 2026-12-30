package irvine.oeis.a083;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a085.A085587;

/**
 * A083843 Total number of distinct cycles in a particular cellular automata of size n.
 * @author Gregory Morse
 */
public class A083843 extends A085587 {

  /** Construct the sequence. */
  public A083843() {
    super(3);
    mN = 2;
  }

  @Override
  public Z next() {
    // All states are sums of translates of the single-cell state.
    final Z period = super.next();
    final Z modulus = Z.ONE.shiftLeft(mN).add(1);
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(period).divisors()) {
      // Fixed points of the d-th power form the kernel of T^d - 1
      // acting by multiplication modulo x^n + 1 over GF(2).
      Z image = Z.ONE;
      for (long j = d.longValueExact(); j > 0; --j) {
        image = step(image);
      }
      final int dim = BinaryPolynomial.gcd(image.xor(Z.ONE), modulus).bitLength() - 1;
      sum = sum.add(Functions.PHI.z(period.divide(d)).shiftLeft(dim));
    }
    return sum.divide(period);
  }
}
