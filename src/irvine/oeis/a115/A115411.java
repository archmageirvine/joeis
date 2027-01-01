package irvine.oeis.a115;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A115411 a(n) = least k such that semiprime(n) divides k-th triangular number.
 * @author Gregory Morse
 */
public class A115411 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A115411() {
    super(1, new A001358(), n -> {
      final Z m = n.multiply2();
      Z best = m.subtract(1);
      for (final Z d : Jaguar.factor(m).divisors()) {
        final Z q = m.divide(d);
        if (!Z.ONE.equals(q) && d.gcd(q).equals(Z.ONE)) {
          // Split m between the coprime factors k and k+1.
          best = best.min(d.multiply(q.subtract(d.modInverse(q))));
        }
      }
      return best;
    });
  }
}
