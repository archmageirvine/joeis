package irvine.oeis.a337;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A337182 a(1) = 1, a(2) = 2; for n&gt;2, a(n) is the smallest number not already used which is a multiple of the product of the most frequently occurring distinct prime factors in a(n-1).
 * @author Gregory Morse
 */
public class A337182 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A337182() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final FactorSequence fs = Jaguar.factor(j);
    int max = 0;
    Z d = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      if (e > max) {
        max = e;
        d = p;
      } else if (e == max) {
        d = d.multiply(p);
      }
    }
    return multiple(d);
  }
}
