package irvine.oeis.a035;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A035616 Coefficient of x^(30-n) in the minimal polynomial for 2^(1/6)+3^(1/5).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A035616 extends FiniteSequence {

  // Newton identities. Summing over the roots of unity kills every
  // monomial whose exponents are not multiples of 6 and 5 respectively.
  private static Z[] coefficients() {
    final Z[] sums = new Z[31];
    final Z[] c = new Z[31];
    c[0] = Z.ONE;
    for (int k = 1; k < c.length; ++k) {
      Z sum = Z.ZERO;
      for (int i = 0; i <= k; i += 6) {
        if ((k - i) % 5 == 0) {
          sum = sum.add(Binomial.binomial(k, i).shiftLeft(i / 6).multiply(Z.THREE.pow((k - i) / 5)));
        }
      }
      sums[k] = sum.multiply(30);
      Z t = Z.ZERO;
      for (int j = 1; j <= k; ++j) {
        t = t.add(sums[j].multiply(c[k - j]));
      }
      c[k] = t.negate().divide(k);
    }
    return c;
  }

  /** Construct the sequence. */
  public A035616() {
    super(0, FINITE, coefficients());
  }
}
