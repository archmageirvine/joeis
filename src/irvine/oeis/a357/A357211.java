package irvine.oeis.a357;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a000.A000521;
import irvine.oeis.a003.A003173;

/**
 * A357211 a(n) is the real cube root of the value of the j-function for the n-th Heegner number A003173(n).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A357211 extends FiniteSequence {

  private Z invariant(final Z h) {
    final boolean odd = h.mod(4) == 3;
    final CR t = CR.valueOf(h).sqrt().multiply(CR.PI).negate();
    final CR q = odd ? t.exp().negate() : t.multiply(2).exp();
    // At |q| <= 1/200 the tail after q^12 is less than 1/2:
    // use |j| < 10^10 on |q| = 1/10 and Cauchy's estimate.
    final A000521 j = new A000521();
    CR power = CR.ONE.divide(q);
    CR sum = CR.ZERO;
    for (int k = -1; k <= 12; ++k) {
      sum = sum.add(power.multiply(j.next()));
      power = power.multiply(q);
    }
    return sum.round();
  }

  /** Construct the sequence. */
  public A357211() {
    super(1, FINITE, new int[0]);
    final A003173 heegner = new A003173();
    Z h;
    while ((h = heegner.next()) != null) {
      final Z j = invariant(h);
      add(j.abs().root(3).multiply(j.signum()));
    }
  }
}
