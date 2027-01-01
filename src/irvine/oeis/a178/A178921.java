package irvine.oeis.a178;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A178921 Product of distances between successive distinct prime divisors of n; zero if n has only 1 distinct prime factor.
 * @author Gregory Morse
 */
public class A178921 extends LambdaSequence {

  /** Construct the sequence. */
  public A178921() {
    super(1, n -> {
      final Z[] p = Jaguar.factor(n).toZArray();
      Z res = p.length < 2 ? Z.ZERO : Z.ONE;
      for (int k = 1; k < p.length; ++k) {
        res = res.multiply(p[k].subtract(p[k - 1]));
      }
      return res;
    });
  }
}
